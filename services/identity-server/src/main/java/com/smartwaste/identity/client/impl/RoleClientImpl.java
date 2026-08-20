package com.smartwaste.identity.client.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.smartwaste.identity.auth.service.TokenService;
import com.smartwaste.identity.client.RoleClient;
import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.dto.response.RoleResponse;
import com.smartwaste.identity.dto.scim.ScimAssignRoleRequest;
import com.smartwaste.identity.dto.scim.ScimRemoveRoleRequest;
import com.smartwaste.identity.dto.scim.ScimRolesResponse;
import com.smartwaste.identity.exception.Wso2UnavailableException;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoleClientImpl implements RoleClient {

    private final RestClient restClient;
    private final TokenService tokenService;
    private final Wso2Properties
    properties;
    @Retry(name = "wso2", fallbackMethod = "getRolesFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "getRolesFallback")
    @Override
    public List<RoleResponse> getRoles() {

        ScimRolesResponse response = restClient.get()
                .uri(properties.getScimBaseUrl() + "/v2/Roles")
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .retrieve()
                .body(ScimRolesResponse.class);

        List<RoleResponse> roles = new ArrayList<>();

        if (response != null && response.getResources() != null) {

            for (ScimRolesResponse.Role role : response.getResources()) {

                RoleResponse dto = new RoleResponse();

                dto.setId(role.getId());
                dto.setDisplayName(role.getDisplayName());

                roles.add(dto);
            }
        }

        return roles;
    }
    
    @Retry(name = "wso2", fallbackMethod = "getRoleByIdFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "getRoleByIdFallback")
    @Override
    public RoleResponse getRoleById(String id) {

        ScimRolesResponse.Role role = restClient.get()
                .uri(properties.getScimBaseUrl() + "/v2/Roles/" + id)
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .retrieve()
                .body(ScimRolesResponse.Role.class);

        RoleResponse response = new RoleResponse();

        response.setId(role.getId());
        response.setDisplayName(role.getDisplayName());

        return response;
    }
    @Retry(name = "wso2", fallbackMethod = "assignRoleFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "assignRoleFallback")
    @Override
    public void assignRole(String roleId, String userId) {

        ScimAssignRoleRequest request =
                new ScimAssignRoleRequest(

                        List.of("urn:ietf:params:scim:api:messages:2.0:PatchOp"),

                        List.of(

                                new ScimAssignRoleRequest.Operation(

                                        "add",

                                        "users",

                                        List.of(
                                                new ScimAssignRoleRequest.User(
                                                        userId
                                                )
                                        )
                                )
                        )
                );

        restClient.patch()

                .uri(properties.getScimBaseUrl()
                        + "/v2/Roles/" + roleId)

                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))

                .body(request)

                .retrieve()

                .toBodilessEntity();
    }
    
    @Retry(name = "wso2", fallbackMethod = "removeRoleFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "removeRoleFallback")
    @Override
    public void removeRole(String roleId, String userId) {

        ScimRemoveRoleRequest request =
                new ScimRemoveRoleRequest(
                        List.of("urn:ietf:params:scim:api:messages:2.0:PatchOp"),
                        List.of(
                                new ScimRemoveRoleRequest.Operation(
                                        "remove",
                                        "users[value eq \"" + userId + "\"]"
                                )
                        )
                );

        restClient.patch()
                .uri(properties.getScimBaseUrl() + "/v2/Roles/" + roleId)
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
    @Retry(name = "wso2", fallbackMethod = "getUserRolesFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "getUserRolesFallback")
    @Override
    public List<RoleResponse> getUserRoles(String userId) {

        ScimRolesResponse response = restClient.get()
                .uri(properties.getScimBaseUrl() + "/v2/Roles")
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .retrieve()
                .body(ScimRolesResponse.class);

        List<RoleResponse> roles = new ArrayList<>();

        if (response == null || response.getResources() == null) {
            return roles;
        }

        for (ScimRolesResponse.Role role : response.getResources()) {

            if (role.getUsers() == null) {
                continue;
            }

            boolean assigned = role.getUsers().stream()
                    .anyMatch(user -> userId.equals(user.getValue()));

            if (assigned) {

                RoleResponse dto = new RoleResponse();

                dto.setId(role.getId());
                dto.setDisplayName(role.getDisplayName());

                roles.add(dto);
            }
        }

        return roles;
    }
    
    private List<RoleResponse> getRolesFallback(Exception ex) {

        log.error("Fallback: getRoles()", ex);

        throw handleFallback(ex);
    }
    
    private RoleResponse getRoleByIdFallback(
            String id,
            Exception ex) {

        log.error("Fallback: getRoleById(). RoleId={}", id, ex);

        throw handleFallback(ex);
    }
    
    private void assignRoleFallback(
            String roleId,
            String userId,
            Exception ex) {

        log.error(
                "Fallback: assignRole(). RoleId={}, UserId={}",
                roleId,
                userId,
                ex);

        throw handleFallback(ex);
    }
    
    private void removeRoleFallback(
            String roleId,
            String userId,
            Exception ex) {

        log.error(
                "Fallback: removeRole(). RoleId={}, UserId={}",
                roleId,
                userId,
                ex);

        throw handleFallback(ex);
    }
    
    
    private List<RoleResponse> getUserRolesFallback(
            String userId,
            Exception ex) {

        log.error("Fallback: getUserRoles(). UserId={}", userId, ex);

        throw handleFallback(ex);
    }
    
    private RuntimeException handleFallback(Exception ex) {

        if (ex instanceof HttpClientErrorException clientException) {
            throw clientException;
        }

        return new Wso2UnavailableException(
                "WSO2 Identity Server is unavailable.",
                ex
        );
    }
    
}