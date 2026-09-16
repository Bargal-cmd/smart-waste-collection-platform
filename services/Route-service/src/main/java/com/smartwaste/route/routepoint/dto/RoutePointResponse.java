package com.smartwaste.route.routepoint.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoutePointResponse {

    private UUID id;

    private UUID routeId;

    private Integer sequence;

    private Double latitude;

    private Double longitude;
}