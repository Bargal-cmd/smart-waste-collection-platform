package com.smartwaste.vehicle.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.vehicle.dto.request.VehicleLocationRequest;
import com.smartwaste.vehicle.dto.response.PageResponse;
import com.smartwaste.vehicle.dto.response.VehicleLocationResponse;
import com.smartwaste.vehicle.service.VehicleLocationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/vehicle-locations")
@RequiredArgsConstructor
@Validated
@Tag(
        name = "Vehicle Location",
        description = "APIs for managing vehicle GPS locations"
)
public class VehicleLocationController {

    private final VehicleLocationService vehicleLocationService;

    // ==========================
    // Save Vehicle Location
    // ==========================

    @Operation(
            summary = "Save Vehicle Location",
            description = "Save a new GPS location for a vehicle"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Location saved successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid request"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Vehicle not found"
            )
    })
    @PostMapping
    public ResponseEntity<VehicleLocationResponse> saveLocation(
            @Valid @RequestBody VehicleLocationRequest request) {

        VehicleLocationResponse response =
                vehicleLocationService.saveLocation(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get Latest Location
    // ==========================

    @Operation(
            summary = "Get Current Vehicle Location",
            description = "Get the latest recorded GPS location of a vehicle"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Current location retrieved successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Location not found"
            )
    })
    @GetMapping("/{vehicleId}/latest")
    public ResponseEntity<VehicleLocationResponse> getLatestLocation(
            @PathVariable UUID vehicleId) {

        VehicleLocationResponse response =
                vehicleLocationService.getLatestLocation(vehicleId);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get Location History
    // ==========================

    @GetMapping("/{vehicleId}/history")
    public ResponseEntity<PageResponse<VehicleLocationResponse>>
            getVehicleLocations(
                    @PathVariable UUID vehicleId,
                    @RequestParam(defaultValue = "0")
                    @Min(
                            value = 0,
                            message = "Page must be greater than or equal to 0"
                    )
                    int page,
                    @RequestParam(defaultValue = "20")
                    @Min(
                            value = 1,
                            message = "Size must be at least 1"
                    )
                    @Max(
                            value = 100,
                            message = "Size must not exceed 100"
                    )
                    int size) {

        PageResponse<VehicleLocationResponse> response =
                vehicleLocationService.getVehicleLocations(
                        vehicleId,
                        page,
                        size
                );

        return ResponseEntity.ok(response);
    }
}