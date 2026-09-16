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
public class RoutePointData {

    private UUID pointId;

    private UUID routeId;

    private Integer sequence;

    private Double latitude;

    private Double longitude;
}