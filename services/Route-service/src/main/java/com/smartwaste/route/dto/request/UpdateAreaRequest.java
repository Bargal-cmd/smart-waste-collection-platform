package com.smartwaste.route.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UpdateAreaRequest {

    @NotBlank(message = "Area code is required")
    @Size(max = 50, message = "Area code must not exceed 50 characters")
    private String areaCode;

    @NotBlank(message = "Area name is required")
    @Size(max = 255, message = "Area name must not exceed 255 characters")
    private String areaName;

    @NotNull(message = "Active status is required")
    private Boolean active;
}