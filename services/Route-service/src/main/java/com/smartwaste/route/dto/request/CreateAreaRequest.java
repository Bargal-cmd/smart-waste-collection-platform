package com.smartwaste.route.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateAreaRequest {

    @NotBlank(message = "Area code is required")
    @Size(max = 50, message = "Area code must not exceed 50 characters")
    private String areaCode;

    @NotBlank(message = "Area name is required")
    @Size(max = 255, message = "Area name must not exceed 255 characters")
    private String areaName;

    @NotNull(message = "Corporation ID is required")
    private UUID corporationId;
    
    @NotNull(message = "Area ID is required")
    private UUID areaId;
}