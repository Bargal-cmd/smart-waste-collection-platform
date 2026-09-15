package com.smartwaste.route.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.route.enums.RouteStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RouteResponse {

    private UUID id;
    


    private String routeCode;

    private String routeName;

    private String startLocation;

    private String endLocation;

    private Double totalDistance;

    private Integer estimatedDuration;
    
    private UUID areaId;

    private UUID assignedVehicleId;

    private RouteStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}