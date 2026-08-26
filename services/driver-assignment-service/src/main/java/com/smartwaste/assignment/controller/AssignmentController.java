package com.smartwaste.assignment.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.assignment.dto.request.CreateAssignmentRequest;
import com.smartwaste.assignment.dto.request.UpdateAssignmentRequest;
import com.smartwaste.assignment.dto.response.AssignmentResponse;
import com.smartwaste.assignment.dto.response.PageResponse;
import com.smartwaste.assignment.service.AssignmentService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/assignments")
@RequiredArgsConstructor
@Validated
public class AssignmentController {

    private final AssignmentService assignmentService;

    // ==========================
    // Create
    // ==========================

    @PostMapping
    public ResponseEntity<AssignmentResponse> createAssignment(
            @Valid @RequestBody CreateAssignmentRequest request) {

        AssignmentResponse response =
                assignmentService.createAssignment(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get By ID
    // ==========================

    @GetMapping("/{id}")
    public ResponseEntity<AssignmentResponse> getAssignmentById(
            @PathVariable UUID id) {

        AssignmentResponse response =
                assignmentService.getAssignmentById(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get All
    // ==========================

    @GetMapping
    public ResponseEntity<PageResponse<AssignmentResponse>> getAllAssignments(
            @RequestParam(defaultValue = "0")
            @Min(
                    value = 0,
                    message = "Page must be greater than or equal to 0"
            )
            int page,

            @RequestParam(defaultValue = "20")
            @Min(
                    value = 1,
                    message = "Size must be at least 1"
            )
            @Max(
                    value = 100,
                    message = "Size must not exceed 100"
            )
            int size,

            @RequestParam(defaultValue = "createdAt,desc")
            String sort) {

        PageResponse<AssignmentResponse> response =
                assignmentService.getAllAssignments(
                        page,
                        size,
                        sort
                );

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Update
    // ==========================

    @PutMapping("/{id}")
    public ResponseEntity<AssignmentResponse> updateAssignment(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateAssignmentRequest request) {

        AssignmentResponse response =
                assignmentService.updateAssignment(id, request);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Delete
    // ==========================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(
            @PathVariable UUID id) {

        assignmentService.deleteAssignment(id);

        return ResponseEntity.noContent().build();
    }
}