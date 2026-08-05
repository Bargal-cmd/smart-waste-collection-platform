package com.smartwaste.identity.group.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.smartwaste.identity.group.dto.request.CreateGroupRequest;
import com.smartwaste.identity.group.dto.response.GroupResponse;
import com.smartwaste.identity.group.dto.response.PageResponse;
import com.smartwaste.identity.group.service.GroupService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
public class GroupController {

    private final GroupService groupService;

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_create')")
    public ResponseEntity<GroupResponse> createGroup(
            @Valid @RequestBody CreateGroupRequest request) {

        return ResponseEntity.ok(groupService.createGroup(request));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_view')")
    public ResponseEntity<PageResponse<GroupResponse>> getGroups(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                groupService.getGroups(page, size)
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_view')")
    public ResponseEntity<GroupResponse> getGroupById(

            @PathVariable String id) {

        return ResponseEntity.ok(
                groupService.getGroupById(id)
        );
    }

    @PostMapping("/{groupId}/members/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_update')")
    public ResponseEntity<String> addMember(
            @PathVariable String groupId,
            @PathVariable String userId) {

        groupService.addMember(groupId, userId);

        return ResponseEntity.ok("Member added successfully.");
    }

    @DeleteMapping("/{groupId}/members/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_update')")
    public ResponseEntity<String> removeMember(
            @PathVariable String groupId,
            @PathVariable String userId) {

        groupService.removeMember(groupId, userId);

        return ResponseEntity.ok("Member removed successfully.");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_delete')")
    public ResponseEntity<String> deleteGroup(
            @PathVariable String id) {

        groupService.deleteGroup(id);

        return ResponseEntity.ok("Group deleted successfully.");
    }
}