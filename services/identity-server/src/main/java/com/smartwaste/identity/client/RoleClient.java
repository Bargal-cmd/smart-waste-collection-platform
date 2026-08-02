package com.smartwaste.identity.client;

import java.util.List;

import com.smartwaste.identity.dto.response.RoleResponse;

public interface RoleClient {

    List<RoleResponse> getRoles();
    RoleResponse getRoleById(String id);
    void assignRole(String roleId, String userId);
    void removeRole(String roleId, String userId);
    List<RoleResponse> getUserRoles(String userId);

}