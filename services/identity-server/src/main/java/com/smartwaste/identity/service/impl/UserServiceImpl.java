package com.smartwaste.identity.service.impl;

import com.smartwaste.identity.client.ScimClient;
import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;
import com.smartwaste.identity.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final ScimClient scimClient;

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {
        return scimClient.createUser(request);
        
    }
    @Override
    public UserResponse getUserById(String id) {
        return scimClient.getUserById(id);
    }
    @Override
    public PageResponse<UserResponse> getUsers(int page, int size) {
        return scimClient.getUsers(page, size);
    }
	@Override
	public UserResponse updateUser(String id, UpdateUserRequest request) {
	    return scimClient.updateUser(id, request);
	}
	@Override
	public void deleteUser(String id) {
	    scimClient.deleteUser(id);
	}
}