package com.smartwaste.route.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateCorporationRequest {

    @NotBlank(message = "Corporation code is required")
    @Size(max = 50, message = "Corporation code must not exceed 50 characters")
    private String corporationCode;

    @NotBlank(message = "Corporation name is required")
    @Size(max = 255, message = "Corporation name must not exceed 255 characters")
    private String corporationName;

    @NotNull(message = "Active status is required")
    private Boolean active;
}