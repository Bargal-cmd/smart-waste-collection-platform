package com.smartwaste.identity.service;

import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;
import com.smartwaste.identity.user.dto.request.ResetPasswordRequest;

public interface UserService {

    CreateUserResponse createUser(CreateUserRequest request);
    PageResponse<UserResponse> getUsers(int page, int size);
    UserResponse getUserById(String id);
    UserResponse updateUser(String id, UpdateUserRequest request);
    void deleteUser(String id);
    void resetPassword(String id, ResetPasswordRequest request);

}