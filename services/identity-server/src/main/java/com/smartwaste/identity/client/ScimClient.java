package com.smartwaste.identity.client;

import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;

public interface ScimClient {

    CreateUserResponse createUser(CreateUserRequest request);
    UserResponse getUserById(String id);
    UserResponse updateUser(String id, UpdateUserRequest request);
    void deleteUser(String id);
    PageResponse<UserResponse> getUsers(int page, int size);
    
}