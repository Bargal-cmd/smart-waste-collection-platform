package com.smartwaste.identity.service.impl;

import org.springframework.stereotype.Service;

import com.smartwaste.identity.audit.enums.AuditAction;
import com.smartwaste.identity.audit.enums.AuditResource;
import com.smartwaste.identity.audit.enums.AuditStatus;
import com.smartwaste.identity.audit.service.AuditLogService;
import com.smartwaste.identity.audit.util.AuditContext;
import com.smartwaste.identity.audit.util.IpAddressResolver;
import com.smartwaste.identity.client.ScimClient;
import com.smartwaste.identity.client.UserClient;
import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;
import com.smartwaste.identity.service.UserService;
import com.smartwaste.identity.user.dto.request.ResetPasswordRequest;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final ScimClient scimClient;
    private final UserClient userClient;
    private final AuditLogService auditLogService;
    private final IpAddressResolver ipAddressResolver;

    @Override
    public CreateUserResponse createUser(CreateUserRequest request) {

        try {

            CreateUserResponse response = scimClient.createUser(request);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.CREATE_USER,
                    AuditResource.USER,
                    response.getId(),
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "User created successfully."
            );

            return response;

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.CREATE_USER,
                    AuditResource.USER,
                    "-",
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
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

        try {

            UserResponse response = scimClient.updateUser(id, request);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.UPDATE_USER,
                    AuditResource.USER,
                    id,
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "User updated successfully."
            );

            return response;

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.UPDATE_USER,
                    AuditResource.USER,
                    id,
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
    }

    @Override
    public void deleteUser(String id) {

        try {

            scimClient.deleteUser(id);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.DELETE_USER,
                    AuditResource.USER,
                    id,
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "User deleted successfully."
            );

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.DELETE_USER,
                    AuditResource.USER,
                    id,
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
    }

    @Override
    public void resetPassword(String id,
                              ResetPasswordRequest request) {

        try {

            userClient.resetPassword(id, request);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.RESET_PASSWORD,
                    AuditResource.USER,
                    id,
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "Password reset successfully."
            );

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.RESET_PASSWORD,
                    AuditResource.USER,
                    id,
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
    }
   
}