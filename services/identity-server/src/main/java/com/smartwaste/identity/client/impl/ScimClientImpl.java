package com.smartwaste.identity.client.impl;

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

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ScimClientImpl implements ScimClient {

    private final RestClient restClient;
    private final Wso2Properties properties;

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {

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
                        .headers(headers -> headers.setBasicAuth(
                                properties.getAdminUsername(),
                                properties.getAdminPassword()))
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
    @Override
    public UserResponse getUserById(String id) {

        ScimUserResponse response = restClient.get()
                .uri(properties.getScimBaseUrl() + "/Users/" + id)
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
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

    @Override
    public void deleteUser(String id) {

        restClient.delete()
                .uri(properties.getScimBaseUrl() + "/Users/" + id)
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
                .retrieve()
                .toBodilessEntity();
    }
    @Override
    public UserResponse updateUser(String id, UpdateUserRequest request) {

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
                        .headers(headers -> headers.setBasicAuth(
                                properties.getAdminUsername(),
                                properties.getAdminPassword()))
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
  @Override
public PageResponse<UserResponse> getUsers(int page, int size) {

    int startIndex = page * size + 1;

    String url = properties.getScimBaseUrl()
            + "/Users?startIndex="
            + startIndex
            + "&count="
            + size;

    ScimUsersResponse response = restClient.get()
            .uri(url)
            .headers(headers -> headers.setBasicAuth(
                    properties.getAdminUsername(),
                    properties.getAdminPassword()))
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
}