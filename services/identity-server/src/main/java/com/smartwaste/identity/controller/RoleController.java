package com.smartwaste.identity.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.identity.dto.response.RoleResponse;
import com.smartwaste.identity.service.RoleService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @GetMapping
    public ResponseEntity<List<RoleResponse>> getRoles() {

        return ResponseEntity.ok(
                roleService.getRoles()
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<RoleResponse> getRoleById(
            @PathVariable String id) {

        return ResponseEntity.ok(
                roleService.getRoleById(id)
        );
    }
    @PostMapping("/{roleId}/users/{userId}")
    public ResponseEntity<String> assignRole(

            @PathVariable String roleId,

            @PathVariable String userId) {

        roleService.assignRole(roleId, userId);

        return ResponseEntity.ok("Role assigned successfully.");
    }
    @DeleteMapping("/{roleId}/users/{userId}")
    public ResponseEntity<String> removeRole(
            @PathVariable String roleId,
            @PathVariable String userId) {

        roleService.removeRole(roleId, userId);

        return ResponseEntity.ok("Role removed successfully.");
    }
    @GetMapping("/users/{userId}/roles")
    public ResponseEntity<List<RoleResponse>> getUserRoles(
            @PathVariable String userId) {

        return ResponseEntity.ok(
                roleService.getUserRoles(userId)
        );
    }
}