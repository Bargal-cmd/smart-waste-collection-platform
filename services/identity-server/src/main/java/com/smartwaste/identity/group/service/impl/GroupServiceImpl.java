package com.smartwaste.identity.group.service.impl;

import org.springframework.stereotype.Service;

import com.smartwaste.identity.audit.enums.AuditAction;
import com.smartwaste.identity.audit.enums.AuditResource;
import com.smartwaste.identity.audit.enums.AuditStatus;
import com.smartwaste.identity.audit.service.AuditLogService;
import com.smartwaste.identity.audit.util.AuditContext;
import com.smartwaste.identity.audit.util.IpAddressResolver;
import com.smartwaste.identity.group.client.GroupClient;
import com.smartwaste.identity.group.dto.request.CreateGroupRequest;
import com.smartwaste.identity.group.dto.response.GroupResponse;
import com.smartwaste.identity.group.dto.response.PageResponse;
import com.smartwaste.identity.group.service.GroupService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupClient groupClient;
    private final AuditLogService auditLogService;
    private final IpAddressResolver ipAddressResolver;

    @Override
    public GroupResponse createGroup(CreateGroupRequest request) {

        try {

            GroupResponse response = groupClient.createGroup(request);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.CREATE_GROUP,
                    AuditResource.GROUP,
                    response.getId(),
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "Group created successfully."
            );

            return response;

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.CREATE_GROUP,
                    AuditResource.GROUP,
                    "-",
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
    }

    @Override
    public PageResponse<GroupResponse> getGroups(int page, int size) {

        return groupClient.getGroups(page, size);
    }

    @Override
    public GroupResponse getGroupById(String id) {

        return groupClient.getGroupById(id);
    }

    @Override
    public void addMember(String groupId, String userId) {

        try {

            groupClient.addMember(groupId, userId);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.ADD_MEMBER,
                    AuditResource.GROUP,
                    groupId,
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "Added user " + userId + " to group."
            );

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.ADD_MEMBER,
                    AuditResource.GROUP,
                    groupId,
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
    }

    @Override
    public void removeMember(String groupId, String userId) {

        try {

            groupClient.removeMember(groupId, userId);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.REMOVE_MEMBER,
                    AuditResource.GROUP,
                    groupId,
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "Removed user " + userId + " from group."
            );

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.REMOVE_MEMBER,
                    AuditResource.GROUP,
                    groupId,
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
    }

    @Override
    public void deleteGroup(String id) {

        try {

            groupClient.deleteGroup(id);

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.DELETE_GROUP,
                    AuditResource.GROUP,
                    id,
                    AuditStatus.SUCCESS,
                    ipAddressResolver.getClientIp(),
                    "Group deleted successfully."
            );

        } catch (Exception ex) {

            auditLogService.log(
                    AuditContext.getCurrentUsername(),
                    AuditAction.DELETE_GROUP,
                    AuditResource.GROUP,
                    id,
                    AuditStatus.FAILED,
                    ipAddressResolver.getClientIp(),
                    ex.getMessage()
            );

            throw ex;
        }
    }
}