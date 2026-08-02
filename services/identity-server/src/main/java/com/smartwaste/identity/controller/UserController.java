package com.smartwaste.identity.controller;

import com.smartwaste.identity.dto.request.CreateUserRequest;
import com.smartwaste.identity.dto.request.UpdateUserRequest;
import com.smartwaste.identity.dto.response.CreateUserResponse;
import com.smartwaste.identity.dto.response.DeleteResponse;
import com.smartwaste.identity.dto.response.PageResponse;
import com.smartwaste.identity.dto.response.UserResponse;
import com.smartwaste.identity.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<CreateUserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request) {

        return ResponseEntity.ok(userService.createUser(request));
    }
    @GetMapping
    public ResponseEntity<PageResponse<UserResponse>> getUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(userService.getUsers(page, size));
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable UUID id) {
        return ResponseEntity.ok(userService.getUserById(id.toString()));
    }
    @PatchMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UpdateUserRequest request) {

        return ResponseEntity.ok(
                userService.updateUser(id, request)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<DeleteResponse> deleteUser(
            @PathVariable String id) {

        userService.deleteUser(id);

        return ResponseEntity.ok(
                new DeleteResponse("User deleted successfully.")
        );
    }
    
}