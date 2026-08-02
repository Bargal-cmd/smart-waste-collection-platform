package com.smartwaste.identity.group.client.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.group.client.GroupClient;
import com.smartwaste.identity.group.dto.request.CreateGroupRequest;
import com.smartwaste.identity.group.dto.response.GroupResponse;
import com.smartwaste.identity.group.dto.response.PageResponse;
import com.smartwaste.identity.group.dto.scim.ScimCreateGroupRequest;
import com.smartwaste.identity.group.dto.scim.ScimGroupMemberPatchRequest;
import com.smartwaste.identity.group.dto.scim.ScimGroupResponse;
import com.smartwaste.identity.group.dto.scim.ScimGroupsResponse;
import com.smartwaste.identity.group.dto.scim.ScimRemoveGroupMemberRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class GroupClientImpl implements GroupClient {

    private final RestClient restClient;
    private final Wso2Properties properties;

    @Override
    public GroupResponse createGroup(CreateGroupRequest request) {

        ScimCreateGroupRequest scimRequest =
                new ScimCreateGroupRequest(
                        List.of("urn:ietf:params:scim:schemas:core:2.0:Group"),
                        request.getDisplayName()
                );

        ScimGroupResponse response = restClient.post()
                .uri(properties.getScimBaseUrl() + "/Groups")
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
                .contentType(MediaType.APPLICATION_JSON)
                .body(scimRequest)
                .retrieve()
                .body(ScimGroupResponse.class);

        GroupResponse result = new GroupResponse();
        result.setId(response.getId());
        result.setDisplayName(response.getDisplayName());
        result.setMessage("Group created successfully.");

        return result;
    }
    @Override
    public PageResponse<GroupResponse> getGroups(int page,int size){

        int startIndex = page * size + 1;

        String url = properties.getScimBaseUrl()
                + "/Groups?startIndex="
                + startIndex
                + "&count="
                + size;

        ScimGroupsResponse response =
                restClient.get()
                        .uri(url)
                        .headers(headers -> headers.setBasicAuth(
                                properties.getAdminUsername(),
                                properties.getAdminPassword()))
                        .retrieve()
                        .body(ScimGroupsResponse.class);

        List<GroupResponse> groups = new ArrayList<>();

        if(response!=null && response.getResources()!=null){

            for(ScimGroupsResponse.Group group:response.getResources()){

                GroupResponse dto = new GroupResponse();

                dto.setId(group.getId());
                dto.setDisplayName(group.getDisplayName());

                groups.add(dto);

            }
        }

        int totalPages=(int)Math.ceil((double)response.getTotalResults()/size);

        return new PageResponse<>(
                groups,
                page,
                size,
                response.getTotalResults(),
                totalPages,
                page==0,
                page>=totalPages-1
        );
    }
    @Override
    public GroupResponse getGroupById(String id){

        ScimGroupsResponse.Group response =
                restClient.get()
                        .uri(properties.getScimBaseUrl()+"/Groups/"+id)
                        .headers(headers -> headers.setBasicAuth(
                                properties.getAdminUsername(),
                                properties.getAdminPassword()))
                        .retrieve()
                        .body(ScimGroupsResponse.Group.class);

        GroupResponse dto=new GroupResponse();

        dto.setId(response.getId());

        dto.setDisplayName(response.getDisplayName());

        return dto;

    }
    @Override
    public void addMember(String groupId, String userId) {

        ScimGroupMemberPatchRequest request =
                new ScimGroupMemberPatchRequest(

                        List.of("urn:ietf:params:scim:api:messages:2.0:PatchOp"),

                        List.of(

                                new ScimGroupMemberPatchRequest.Operation(

                                        "add",

                                        "members",

                                        List.of(
                                                new ScimGroupMemberPatchRequest.Member(
                                                        userId
                                                )
                                        )
                                )
                        )
                );

        restClient.patch()
                .uri(properties.getScimBaseUrl() + "/Groups/" + groupId)
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
    @Override
    public void removeMember(String groupId,String userId){

        ScimRemoveGroupMemberRequest request =
                new ScimRemoveGroupMemberRequest(

                        List.of("urn:ietf:params:scim:api:messages:2.0:PatchOp"),

                        List.of(
                                new ScimRemoveGroupMemberRequest.Operation(
                                        "remove",
                                        "members[value eq \"" + userId + "\"]"
                                )
                        )
                );

        restClient.patch()
                .uri(properties.getScimBaseUrl()+"/Groups/"+groupId)
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
    @Override
    public void deleteGroup(String id){

        restClient.delete()
                .uri(properties.getScimBaseUrl()+"/Groups/"+id)
                .headers(headers -> headers.setBasicAuth(
                        properties.getAdminUsername(),
                        properties.getAdminPassword()))
                .retrieve()
                .toBodilessEntity();
    }
}