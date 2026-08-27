package com.smartwaste.tracking.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateLocationRequest {

    @NotNull(message = "Vehicle ID is required")
    private UUID vehicleId;

    @NotNull(message = "Latitude is required")
    @DecimalMin(
            value = "-90.0",
            message = "Latitude must be greater than or equal to -90"
    )
    @DecimalMax(
            value = "90.0",
            message = "Latitude must be less than or equal to 90"
    )
    private Double latitude;

    @NotNull(message = "Longitude is required")
    @DecimalMin(
            value = "-180.0",
            message = "Longitude must be greater than or equal to -180"
    )
    @DecimalMax(
            value = "180.0",
            message = "Longitude must be less than or equal to 180"
    )
    private Double longitude;

    @DecimalMin(
            value = "0.0",
            message = "Speed cannot be negative"
    )
    private Double speed;

    @DecimalMin(
            value = "0.0",
            message = "Heading must be between 0 and 360"
    )
    @DecimalMax(
            value = "360.0",
            message = "Heading must be between 0 and 360"
    )
    private Double heading;
}