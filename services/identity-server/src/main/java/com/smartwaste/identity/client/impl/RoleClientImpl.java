package com.smartwaste.identity.client.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.smartwaste.identity.client.RoleClient;
import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.dto.response.RoleResponse;
import com.smartwaste.identity.dto.scim.ScimAssignRoleRequest;
import com.smartwaste.identity.dto.scim.ScimRemoveRoleRequest;
import com.smartwaste.identity.dto.scim.ScimRolesResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleClientImpl implements RoleClient {

    private final RestClient restClient;

    private final Wso2Properties
    properties;

    @Override
    public List<RoleResponse> getRoles() {

        ScimRolesResponse response = restClient.get()
                .uri(properties.getScimBaseUrl() + "/v2/Roles")
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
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
    @Override
    public RoleResponse getRoleById(String id) {

        ScimRolesResponse.Role role = restClient.get()
                .uri(properties.getScimBaseUrl() + "/v2/Roles/" + id)
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
                .retrieve()
                .body(ScimRolesResponse.Role.class);

        RoleResponse response = new RoleResponse();

        response.setId(role.getId());
        response.setDisplayName(role.getDisplayName());

        return response;
    }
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

                .headers(headers -> headers.setBasicAuth(

                        properties.getAdminUsername(),

                        properties.getAdminPassword()))

                .body(request)

                .retrieve()

                .toBodilessEntity();
    }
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
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
    @Override
    public List<RoleResponse> getUserRoles(String userId) {

        ScimRolesResponse response = restClient.get()
                .uri(properties.getScimBaseUrl() + "/v2/Roles")
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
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
    
}