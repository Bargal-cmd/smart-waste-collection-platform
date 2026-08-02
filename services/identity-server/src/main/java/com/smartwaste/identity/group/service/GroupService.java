package com.smartwaste.identity.group.service;

import com.smartwaste.identity.group.dto.request.CreateGroupRequest;
import com.smartwaste.identity.group.dto.response.GroupResponse;
import com.smartwaste.identity.group.dto.response.PageResponse;

public interface GroupService {

    GroupResponse createGroup(CreateGroupRequest request);
    PageResponse<GroupResponse> getGroups(int page,int size);
    GroupResponse getGroupById(String id);
    void addMember(String groupId, String userId);
    void removeMember(String groupId,String userId);
    void deleteGroup(String id);

}