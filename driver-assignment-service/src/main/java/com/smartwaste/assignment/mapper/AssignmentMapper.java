package com.smartwaste.assignment.mapper;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.smartwaste.assignment.dto.request.CreateAssignmentRequest;
import com.smartwaste.assignment.dto.response.AssignmentResponse;
import com.smartwaste.assignment.entity.DriverAssignment;
import com.smartwaste.assignment.enums.AssignmentStatus;

@Component
public class AssignmentMapper {

    public DriverAssignment toEntity(CreateAssignmentRequest request) {

        LocalDateTime now = LocalDateTime.now();

        return DriverAssignment.builder()
                .driverId(request.getDriverId())
                .vehicleId(request.getVehicleId())
                .status(AssignmentStatus.ASSIGNED)
                .assignedAt(now)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    public AssignmentResponse toResponse(DriverAssignment assignment) {

        return AssignmentResponse.builder()
                .id(assignment.getId())
                .driverId(assignment.getDriverId())
                .vehicleId(assignment.getVehicleId())
                .status(assignment.getStatus())
                .assignedAt(assignment.getAssignedAt())
                .unassignedAt(assignment.getUnassignedAt())
                .createdAt(assignment.getCreatedAt())
                .updatedAt(assignment.getUpdatedAt())
                .build();
    }
}