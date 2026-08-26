package com.smartwaste.identity.group.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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

    // ==========================
    // Create Group
    // ==========================

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_create')")
    public ResponseEntity<GroupResponse> createGroup(
            @Valid @RequestBody CreateGroupRequest request) {

        GroupResponse response =
                groupService.createGroup(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get Groups
    // ==========================

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_view')")
    public ResponseEntity<PageResponse<GroupResponse>> getGroups(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        PageResponse<GroupResponse> response =
                groupService.getGroups(page, size);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get Group By ID
    // ==========================

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_view')")
    public ResponseEntity<GroupResponse> getGroupById(
            @PathVariable String id) {

        GroupResponse response =
                groupService.getGroupById(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Add Member
    // ==========================

    @PostMapping("/{groupId}/members/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_update')")
    public ResponseEntity<Void> addMember(
            @PathVariable String groupId,
            @PathVariable String userId) {

        groupService.addMember(groupId, userId);

        return ResponseEntity.noContent().build();
    }

    // ==========================
    // Remove Member
    // ==========================

    @DeleteMapping("/{groupId}/members/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_update')")
    public ResponseEntity<Void> removeMember(
            @PathVariable String groupId,
            @PathVariable String userId) {

        groupService.removeMember(groupId, userId);

        return ResponseEntity.noContent().build();
    }

    // ==========================
    // Delete Group
    // ==========================

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_group_mgt_delete')")
    public ResponseEntity<Void> deleteGroup(
            @PathVariable String id) {

        groupService.deleteGroup(id);

        return ResponseEntity.noContent().build();
    }
}