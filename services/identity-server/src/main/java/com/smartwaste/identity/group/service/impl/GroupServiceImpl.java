package com.smartwaste.identity.group.service.impl;

import org.springframework.stereotype.Service;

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

    @Override
    public GroupResponse createGroup(CreateGroupRequest request) {
        return groupClient.createGroup(request);
    }
    @Override
    public PageResponse<GroupResponse> getGroups(int page,int size){
        return groupClient.getGroups(page,size);
    }
    @Override
    public GroupResponse getGroupById(String id){

        return groupClient.getGroupById(id);

    }
    @Override
    public void addMember(String groupId, String userId) {
        groupClient.addMember(groupId, userId);
    }
    @Override
    public void removeMember(String groupId,String userId){

        groupClient.removeMember(groupId,userId);

    }
    @Override
    public void deleteGroup(String id){

        groupClient.deleteGroup(id);

    }
}