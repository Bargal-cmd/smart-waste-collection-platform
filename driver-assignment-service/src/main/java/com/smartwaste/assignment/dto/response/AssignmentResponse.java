package com.smartwaste.assignment.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.assignment.enums.AssignmentStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AssignmentResponse {

    private UUID id;

    private UUID driverId;

    private UUID vehicleId;

    private AssignmentStatus status;

    private LocalDateTime assignedAt;

    private LocalDateTime unassignedAt;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}