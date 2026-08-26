package com.smartwaste.identity.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;
import com.smartwaste.identity.service.UserService;
import com.smartwaste.identity.user.dto.request.ResetPasswordRequest;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@SecurityRequirement(name = "Bearer Authentication")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ==========================
    // Create User
    // ==========================

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_create')")
    public ResponseEntity<CreateUserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        CreateUserResponse response =
                userService.createUser(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get Users
    // ==========================

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_list')")
    public ResponseEntity<PageResponse<UserResponse>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        PageResponse<UserResponse> response =
                userService.getUsers(page, size);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get User By ID
    // ==========================

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_view')")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable UUID id) {

        UserResponse response =
                userService.getUserById(id.toString());

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Update User
    // ==========================

    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_update')")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UpdateUserRequest request) {

        UserResponse response =
                userService.updateUser(id, request);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Delete User
    // ==========================

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_delete')")
    public ResponseEntity<Void> deleteUser(
            @PathVariable String id) {

        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }

    // ==========================
    // Reset Password
    // ==========================

    @PostMapping("/{id}/reset-password")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_update')")
    public ResponseEntity<String> resetPassword(
            @PathVariable String id,
            @Valid @RequestBody ResetPasswordRequest request) {

        userService.resetPassword(id, request);

        return ResponseEntity.ok(
                "Password reset successfully."
        );
    }
}