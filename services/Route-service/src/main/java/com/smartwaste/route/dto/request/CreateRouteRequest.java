package com.smartwaste.route.dto.request;

import java.util.UUID;

import com.smartwaste.route.enums.RouteStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class CreateRouteRequest {

    @NotBlank(message = "Route code is required")
    private String routeCode;

    @NotBlank(message = "Route name is required")
    private String routeName;

    @NotBlank(message = "Start location is required")
    private String startLocation;

    @NotBlank(message = "End location is required")
    private String endLocation;
    @NotNull(message = "Total distance is required")
    @Positive(message = "Total distance must be greater than 0")
    private Double totalDistance;

    @NotNull(message = "Estimated duration is required")
    @Positive(message = "Estimated duration must be greater than 0")
    private Integer estimatedDuration;
    
    @NotNull(message = "Area ID is required")
    private UUID areaId;

    private UUID assignedVehicleId;

    @NotNull(message = "Status is required")
    private RouteStatus status;
    

}