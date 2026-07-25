package com.smartwaste.assignment.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateAssignmentRequest {

    @NotNull(message = "Driver Id is required")
    private UUID driverId;

    @NotNull(message = "Vehicle Id is required")
    private UUID vehicleId;

}