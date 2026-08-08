package com.smartwaste.vehicle.dto.request;



import com.smartwaste.vehicle.enums.VehicleStatus;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class VehicleStatusUpdateRequest {

    @NotNull(message = "Vehicle status is required")
    private VehicleStatus status;
}