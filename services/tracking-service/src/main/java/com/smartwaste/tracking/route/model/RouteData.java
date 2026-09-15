package com.smartwaste.tracking.route.model;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RouteData {

    private UUID routeId;

    private String routeCode;

    private String routeName;

    private UUID areaId;

    private UUID assignedVehicleId;

    private String status;
}