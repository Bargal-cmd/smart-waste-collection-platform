package com.smartwaste.identity.group.client.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.smartwaste.identity.auth.service.TokenService;
import com.smartwaste.identity.config.Wso2Properties;
import com.smartwaste.identity.exception.Wso2UnavailableException;
import com.smartwaste.identity.group.client.GroupClient;
import com.smartwaste.identity.group.dto.request.CreateGroupRequest;
import com.smartwaste.identity.group.dto.response.GroupResponse;
import com.smartwaste.identity.group.dto.response.PageResponse;
import com.smartwaste.identity.group.dto.scim.ScimCreateGroupRequest;
import com.smartwaste.identity.group.dto.scim.ScimGroupMemberPatchRequest;
import com.smartwaste.identity.group.dto.scim.ScimGroupResponse;
import com.smartwaste.identity.group.dto.scim.ScimGroupsResponse;
import com.smartwaste.identity.group.dto.scim.ScimRemoveGroupMemberRequest;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Slf4j
@Service
@RequiredArgsConstructor
public class GroupClientImpl implements GroupClient {

    private final RestClient restClient;
    private final Wso2Properties properties;
    private final TokenService tokenService;

    @Retry(name = "wso2", fallbackMethod = "createGroupFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "createGroupFallback")
    @Override
    public GroupResponse createGroup(CreateGroupRequest request) {

        ScimCreateGroupRequest scimRequest =
                new ScimCreateGroupRequest(
                        List.of("urn:ietf:params:scim:schemas:core:2.0:Group"),
                        request.getDisplayName()
                );

        ScimGroupResponse response = restClient.post()
                .uri(properties.getScimBaseUrl() + "/Groups")
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .contentType(MediaType.APPLICATION_JSON)
                .body(scimRequest)
                .retrieve()
                .body(ScimGroupResponse.class);

        GroupResponse result = new GroupResponse();
        result.setId(response.getId());
        result.setDisplayName(response.getDisplayName());
        

        return result;
    }
    @Retry(name = "wso2", fallbackMethod = "getGroupsFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "getGroupsFallback")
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
                        .headers(headers -> headers.setBearerAuth(
                                tokenService.getAccessToken()))
                        .retrieve()
                        .body(ScimGroupsResponse.class);

        List<GroupResponse> groups = new ArrayList<>();
        if (response == null) {
            throw new Wso2UnavailableException(
                    "Invalid response received from WSO2 Identity Server"
                   
            );
        }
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
    @Retry(name = "wso2", fallbackMethod = "getGroupByIdFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "getGroupByIdFallback")
    @Override
    public GroupResponse getGroupById(String id){

        ScimGroupsResponse.Group response =
                restClient.get()
                        .uri(properties.getScimBaseUrl()+"/Groups/"+id)
                        .headers(headers -> headers.setBearerAuth(
                                tokenService.getAccessToken()))
                        .retrieve()
                        .body(ScimGroupsResponse.Group.class);

        GroupResponse dto=new GroupResponse();

        dto.setId(response.getId());

        dto.setDisplayName(response.getDisplayName());

        return dto;

    }
    @Retry(name = "wso2", fallbackMethod = "addMemberFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "addMemberFallback")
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
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
    @Retry(name = "wso2", fallbackMethod = "removeMemberFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "removeMemberFallback")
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
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .body(request)
                .retrieve()
                .toBodilessEntity();
    }
    @Retry(name = "wso2", fallbackMethod = "deleteGroupFallback")
    @CircuitBreaker(name = "wso2", fallbackMethod = "deleteGroupFallback")
    @Override
    public void deleteGroup(String id){

        restClient.delete()
                .uri(properties.getScimBaseUrl()+"/Groups/"+id)
                .headers(headers -> headers.setBearerAuth(
                        tokenService.getAccessToken()))
                .retrieve()
                .toBodilessEntity();
    }
    
    private PageResponse<GroupResponse> getGroupsFallback(
            int page,
            int size,
            Exception ex) {

        log.error("Fallback: getGroups(). Page={}, Size={}", page, size, ex);

        throw handleFallback(ex);
    }
    
    private GroupResponse getGroupByIdFallback(
            String id,
            Exception ex) {

        log.error("Fallback: getGroupById(). GroupId={}", id, ex);

        throw handleFallback(ex);
    }
    
    
    private void addMemberFallback(
            String groupId,
            String userId,
            Exception ex) {

        log.error(
                "Fallback: addMember(). GroupId={}, UserId={}",
                groupId,
                userId,
                ex);

        throw handleFallback(ex);
    }
    
    private void removeMemberFallback(
            String groupId,
            String userId,
            Exception ex) {

        log.error(
                "Fallback: removeMember(). GroupId={}, UserId={}",
                groupId,
                userId,
                ex);

        throw handleFallback(ex);
    }
    private void deleteGroupFallback(
            String id,
            Exception ex) {

        log.error("Fallback: deleteGroup(). GroupId={}", id, ex);

        throw handleFallback(ex);
    }
    private GroupResponse createGroupFallback(
            CreateGroupRequest request,
            Exception ex) {

        log.error("Fallback: createGroup()", ex);

        throw handleFallback(ex);
    }
    private RuntimeException handleFallback(Exception ex) {

        if (ex instanceof HttpClientErrorException clientException) {
            throw clientException;
        }

        return new Wso2UnavailableException(
                "WSO2 Identity Server is unavailable.",
                ex
        );
    }
    
}