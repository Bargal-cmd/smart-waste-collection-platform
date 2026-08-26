package com.smartwaste.identity.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.identity.dto.response.RoleResponse;
import com.smartwaste.identity.service.RoleService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    // ==========================
    // Get All Roles
    // ==========================

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_view')")
    public ResponseEntity<List<RoleResponse>> getRoles() {

        List<RoleResponse> response =
                roleService.getRoles();

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get Role By ID
    // ==========================

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_view')")
    public ResponseEntity<RoleResponse> getRoleById(
            @PathVariable String id) {

        RoleResponse response =
                roleService.getRoleById(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Assign Role
    // ==========================

    @PostMapping("/{roleId}/users/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_update')")
    public ResponseEntity<String> assignRole(
            @PathVariable String roleId,
            @PathVariable String userId) {

        roleService.assignRole(roleId, userId);

        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    // ==========================
    // Remove Role
    // ==========================

    @DeleteMapping("/{roleId}/users/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_update')")
    public ResponseEntity<Void> removeRole(
            @PathVariable String roleId,
            @PathVariable String userId) {

        roleService.removeRole(roleId, userId);

        return ResponseEntity.noContent().build();
    }

    // ==========================
    // Get User Roles
    // ==========================

    @GetMapping("/users/{userId}/roles")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_view')")
    public ResponseEntity<List<RoleResponse>> getUserRoles(
            @PathVariable String userId) {

        List<RoleResponse> response =
                roleService.getUserRoles(userId);

        return ResponseEntity.ok(response);
    }
}