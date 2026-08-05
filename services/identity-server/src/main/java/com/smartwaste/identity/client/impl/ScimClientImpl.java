package com.smartwaste.identity.client.impl;

import com.smartwaste.identity.auth.service.TokenService;

import com.smartwaste.identity.client.ScimClient;
import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;
import com.smartwaste.identity.dto.scim.ScimCreateUserRequest;
import com.smartwaste.identity.dto.scim.ScimPatchUserRequest;
import com.smartwaste.identity.dto.scim.ScimUserResponse;
import com.smartwaste.identity.dto.scim.ScimUsersResponse;
import com.smartwaste.identity.exception.Wso2UnavailableException;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
@RequiredArgsConstructor
public class ScimClientImpl implements ScimClient {

    private final RestClient restClient;
    private final Wso2Properties properties;
    private final TokenService tokenService;
  
    @Retry(name = "wso2", fallbackMethod = "createUserFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "createUserFallback")
    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
    	 log.info("Creating user in WSO2. Username={}", request.getUsername());
        ScimCreateUserRequest scimRequest =
                new ScimCreateUserRequest(
                        List.of("urn:ietf:params:scim:schemas:core:2.0:User"),
                        request.getUsername(),
                        request.getPassword(),
                        new ScimCreateUserRequest.Name(
                                request.getFirstName(),
                                request.getLastName()
                        ),
                        List.of(
                                new ScimCreateUserRequest.Email(
                                        request.getEmail(),
                                        true
                                )
                        )
                ); 

        ScimUserResponse response =
                restClient.post()
                        .uri(properties.getScimBaseUrl() + "/Users")
                        .headers(headers -> headers.setBearerAuth(
                                tokenService.getAccessToken()))
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(scimRequest)
                        .retrieve()
                        .body(ScimUserResponse.class);

        CreateUserResponse result = new CreateUserResponse();
        result.setId(response.getId());
        result.setUsername(response.getUserName());
        result.setMessage("User created successfully.");

        return result;
    }
    
    @Retry(name = "wso2", fallbackMethod = "getUserByIdFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "getUserByIdFallback")
    @Override
    public UserResponse getUserById(String id) {
    	
    	log.info("Fetching user from WSO2. UserId={}", id);

        ScimUserResponse response = restClient.get()
                .uri(properties.getScimBaseUrl() + "/Users/" + id)
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .retrieve()
                .body(ScimUserResponse.class);

        UserResponse dto = new UserResponse();

        dto.setId(response.getId());
        dto.setUsername(response.getUserName());

        if (response.getName() != null) {
            dto.setFirstName(response.getName().getGivenName());
            dto.setLastName(response.getName().getFamilyName());
        }

        if (response.getEmails() != null && !response.getEmails().isEmpty()) {
            dto.setEmail(response.getEmails().get(0).getValue());
        }

        return dto;
    }
 
    
    @Retry(name = "wso2", fallbackMethod = "deleteUserFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "deleteUserFallback")
    @Override
    public void deleteUser(String id) {

    	 log.info("Deleting user from WSO2. UserId={}", id);
        restClient.delete()
                .uri(properties.getScimBaseUrl() + "/Users/" + id)
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .retrieve()
                .toBodilessEntity();
    }
    
    @Retry(name = "wso2", fallbackMethod = "updateUserFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "updateUserFallback")
    @Override
    public UserResponse updateUser(String id, UpdateUserRequest request) {
    	
    	log.info("Updating user in WSO2. UserId={}", id);
        ScimPatchUserRequest patchRequest =
                new ScimPatchUserRequest(
                        List.of("urn:ietf:params:scim:api:messages:2.0:PatchOp"),
                        List.of(
                                new ScimPatchUserRequest.Operation(
                                        "replace",
                                        new ScimPatchUserRequest.Value(
                                                new ScimPatchUserRequest.Name(
                                                        request.getFirstName(),
                                                        request.getLastName()
                                                ),
                                                List.of(
                                                        new ScimPatchUserRequest.Email(
                                                                request.getEmail(),
                                                                true
                                                        )
                                                )
                                        )
                                )
                        )
                );

        ScimUserResponse response =
                restClient.patch()
                        .uri(properties.getScimBaseUrl() + "/Users/" + id)
                        .headers(headers -> headers.setBearerAuth(
                                tokenService.getAccessToken()))
                        .body(patchRequest)
                        .retrieve()
                        .body(ScimUserResponse.class);

        UserResponse dto = new UserResponse();

        dto.setId(response.getId());
        dto.setUsername(response.getUserName());

        if (response.getName() != null) {
            dto.setFirstName(response.getName().getGivenName());
            dto.setLastName(response.getName().getFamilyName());
        }

        if (response.getEmails() != null && !response.getEmails().isEmpty()) {
            dto.setEmail(response.getEmails().get(0).getValue());
        }

        return dto;
    }
    
    @Retry(name = "wso2", fallbackMethod = "getUsersFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "getUsersFallback")
  @Override
public PageResponse<UserResponse> getUsers(int page, int size) {

    	log.info("Fetching users from WSO2. Page={}, Size={}", page, size);
    int startIndex = page * size + 1;

    String url = properties.getScimBaseUrl()
            + "/Users?startIndex="
            + startIndex
            + "&count="
            + size;

    ScimUsersResponse response = restClient.get()
            .uri(url)
            .headers(headers -> headers.setBearerAuth(
                    tokenService.getAccessToken()))
            .retrieve()
            .body(ScimUsersResponse.class);

    List<UserResponse> users = new ArrayList<>();

    if (response != null && response.getResources() != null) {

        for (ScimUsersResponse.Resource user : response.getResources()) {

            UserResponse dto = new UserResponse();

            dto.setId(user.getId());
            dto.setUsername(user.getUserName());

            if (user.getName() != null) {
                dto.setFirstName(user.getName().getGivenName());
                dto.setLastName(user.getName().getFamilyName());
            }

            if (user.getEmails() != null && !user.getEmails().isEmpty()) {
                dto.setEmail(user.getEmails().get(0).getValue());
            }

            users.add(dto);
        }
    }

    int totalResults = response != null ? response.getTotalResults() : 0;
    int totalPages = (int) Math.ceil((double) totalResults / size);

    return new PageResponse<>(
            users,
            page,
            size,
            totalResults,
            totalPages,
            page == 0,
            page >= totalPages - 1
    );
}
    private CreateUserResponse createUserFallback(
            CreateUserRequest request,
            Exception ex) {

        throw handleFallback(ex);
    }
    
    
    private UserResponse getUserByIdFallback(
            String id,
            Exception ex) {

        throw handleFallback(ex);
    }
    
    
    private void deleteUserFallback(
            String id,
            Exception ex) {

        throw handleFallback(ex);
    }
    
    
    private PageResponse<UserResponse> getUsersFallback(
            int page,
            int size,
            Exception ex) {

    	throw handleFallback(ex);
    }
    
    
    
    private RuntimeException handleFallback(Exception ex) {

        if (ex instanceof HttpClientErrorException clientException) {
            return clientException;
        }

        return new Wso2UnavailableException(
                "WSO2 Identity Server is unavailable.",
                ex
        );
    }
    
}