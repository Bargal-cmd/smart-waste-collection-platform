package com.smartwaste.identity.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smartwaste.identity.client.RoleClient;
import com.smartwaste.identity.dto.response.RoleResponse;
import com.smartwaste.identity.service.RoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class RoleServiceImpl implements RoleService {

    private final RoleClient roleClient;

    @Override
    public List<RoleResponse> getRoles() {
        return roleClient.getRoles();
    }
    @Override
    public RoleResponse getRoleById(String id) {
        return roleClient.getRoleById(id);
    }
    @Override
    public void assignRole(String roleId, String userId) {

        roleClient.assignRole(roleId, userId);

    }
    @Override
    public void removeRole(String roleId, String userId) {
        roleClient.removeRole(roleId, userId);
    }
    @Override
    public List<RoleResponse> getUserRoles(String userId) {
        return roleClient.getUserRoles(userId);
    }
}