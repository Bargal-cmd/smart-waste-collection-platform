package com.smartwaste.identity.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.smartwaste.identity.audit.enums.AuditAction;
import com.smartwaste.identity.audit.enums.AuditResource;
import com.smartwaste.identity.audit.enums.AuditStatus;
import com.smartwaste.identity.audit.service.AuditLogService;
import com.smartwaste.identity.audit.util.AuditContext;
import com.smartwaste.identity.audit.util.IpAddressResolver;
import com.smartwaste.identity.client.RoleClient;
import com.smartwaste.identity.dto.response.RoleResponse;
import com.smartwaste.identity.service.RoleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleClient roleClient;
    private final AuditLogService auditLogService;
    private final IpAddressResolver ipAddressResolver;

    @Override
    public List<RoleResponse> getRoles() {

        List<RoleResponse> roles = roleClient.getRoles();

        auditLogService.log(
                AuditContext.getCurrentUsername(),
                AuditAction.GET_ROLES,
                AuditResource.ROLE,
                "-",
                AuditStatus.SUCCESS,
                ipAddressResolver.getClientIp(),
                "Fetched all roles."
        );

        return roles;
    }

    @Override
    public RoleResponse getRoleById(String id) {

        RoleResponse response = roleClient.getRoleById(id);

        auditLogService.log(
                AuditContext.getCurrentUsername(),
                AuditAction.GET_ROLE,
                AuditResource.ROLE,
                id,
                AuditStatus.SUCCESS,
                ipAddressResolver.getClientIp(),
                "Fetched role by id."
        );

        return response;
    }

    @Override
    public void assignRole(String roleId, String userId) {

        roleClient.assignRole(roleId, userId);

        auditLogService.log(
                AuditContext.getCurrentUsername(),
                AuditAction.ASSIGN_ROLE,
                AuditResource.ROLE,
                roleId,
                AuditStatus.SUCCESS,
                ipAddressResolver.getClientIp(),
                "Assigned role to user : " + userId
        );
    }

    @Override
    public void removeRole(String roleId, String userId) {

        roleClient.removeRole(roleId, userId);

        auditLogService.log(
                AuditContext.getCurrentUsername(),
                AuditAction.REMOVE_ROLE,
                AuditResource.ROLE,
                roleId,
                AuditStatus.SUCCESS,
                ipAddressResolver.getClientIp(),
                "Removed role from user : " + userId
        );
    }

    @Override
    public List<RoleResponse> getUserRoles(String userId) {

        List<RoleResponse> roles = roleClient.getUserRoles(userId);

        auditLogService.log(
                AuditContext.getCurrentUsername(),
                AuditAction.GET_USER_ROLES,
                AuditResource.ROLE,
                userId,
                AuditStatus.SUCCESS,
                ipAddressResolver.getClientIp(),
                "Fetched user roles."
        );

        return roles;
    }
}