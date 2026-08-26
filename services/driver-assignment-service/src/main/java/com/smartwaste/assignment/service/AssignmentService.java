package com.smartwaste.assignment.service;

import java.util.UUID;

import com.smartwaste.assignment.dto.request.CreateAssignmentRequest;
import com.smartwaste.assignment.dto.request.UpdateAssignmentRequest;
import com.smartwaste.assignment.dto.response.AssignmentResponse;
import com.smartwaste.assignment.dto.response.PageResponse;

public interface AssignmentService {

    AssignmentResponse createAssignment(
            CreateAssignmentRequest request);

    AssignmentResponse getAssignmentById(
            UUID id);

    PageResponse<AssignmentResponse> getAllAssignments(
            int page,
            int size,
            String sort);

    AssignmentResponse updateAssignment(
            UUID id,
            UpdateAssignmentRequest request);

    void deleteAssignment(UUID id);
}