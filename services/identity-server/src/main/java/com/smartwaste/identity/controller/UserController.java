package com.smartwaste.identity.controller;

import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.DeleteResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;
import com.smartwaste.identity.service.UserService;
import com.smartwaste.identity.user.dto.request.ResetPasswordRequest;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@SecurityRequirement(name = "Bearer Authentication")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_create')")
    public ResponseEntity<CreateUserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        return ResponseEntity.ok(userService.createUser(request));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_list')")
    public ResponseEntity<PageResponse<UserResponse>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(userService.getUsers(page, size));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_view')")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {

        return ResponseEntity.ok(userService.getUserById(id.toString()));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_update')")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UpdateUserRequest request) {

        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_delete')")
    public ResponseEntity<DeleteResponse> deleteUser(
            @PathVariable String id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                new DeleteResponse("User deleted successfully.")
        );
    }

    @PostMapping("/{id}/reset-password")
    @PreAuthorize("hasAuthority('SCOPE_internal_user_mgt_update')")
    public ResponseEntity<String> resetPassword(

            @PathVariable String id,

            @Valid @RequestBody ResetPasswordRequest request) {

        userService.resetPassword(id, request);

        return ResponseEntity.ok("Password reset successfully.");
    }
}