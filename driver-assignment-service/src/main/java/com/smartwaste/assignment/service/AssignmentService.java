package com.smartwaste.assignment.service;

import java.util.List;
import java.util.UUID;

import com.smartwaste.assignment.dto.request.CreateAssignmentRequest;
import com.smartwaste.assignment.dto.request.UpdateAssignmentRequest;
import com.smartwaste.assignment.dto.response.AssignmentResponse;

public interface AssignmentService {

    AssignmentResponse createAssignment(CreateAssignmentRequest request);

    AssignmentResponse getAssignmentById(UUID id);

    List<AssignmentResponse> getAllAssignments();

    AssignmentResponse updateAssignment(UUID id,
                                        UpdateAssignmentRequest request);

    void deleteAssignment(UUID id);

}