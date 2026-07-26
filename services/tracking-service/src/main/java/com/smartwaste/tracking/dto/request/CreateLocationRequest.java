package com.smartwaste.tracking.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateLocationRequest {

    @NotNull
    private UUID vehicleId;

    @NotNull
    private Double latitude;

    @NotNull
    private Double longitude;

    private Double speed;

    private Double heading;
}