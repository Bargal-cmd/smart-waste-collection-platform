package com.smartwaste.route.routepoint.dto;

import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Data
public class CreateRoutePointRequest {

    @NotNull
    private Integer sequence;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;
}