package com.smartwaste.identity.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_view')")
    public ResponseEntity<List<RoleResponse>> getRoles() {

        return ResponseEntity.ok(
                roleService.getRoles()
        );
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_view')")
    public ResponseEntity<RoleResponse> getRoleById(
            @PathVariable String id) {

        return ResponseEntity.ok(
                roleService.getRoleById(id)
        );
    }

    @PostMapping("/{roleId}/users/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_update')")
    public ResponseEntity<String> assignRole(

            @PathVariable String roleId,

            @PathVariable String userId) {

        roleService.assignRole(roleId, userId);

        return ResponseEntity.ok("Role assigned successfully.");
    }

    @DeleteMapping("/{roleId}/users/{userId}")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_update')")
    public ResponseEntity<String> removeRole(
            @PathVariable String roleId,
            @PathVariable String userId) {

        roleService.removeRole(roleId, userId);

        return ResponseEntity.ok("Role removed successfully.");
    }

    @GetMapping("/users/{userId}/roles")
    @PreAuthorize("hasAuthority('SCOPE_internal_role_mgt_view')")
    public ResponseEntity<List<RoleResponse>> getUserRoles(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                roleService.getUserRoles(userId)
        );
    }
}