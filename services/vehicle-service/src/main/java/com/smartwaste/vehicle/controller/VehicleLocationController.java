package com.smartwaste.vehicle.controller;

import com.smartwaste.vehicle.dto.request.VehicleLocationRequest;
import com.smartwaste.vehicle.dto.response.VehicleLocationResponse;
import com.smartwaste.vehicle.service.VehicleLocationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/v1/vehicle-locations")
@RequiredArgsConstructor
@Tag(name = "Vehicle Location", description = "APIs for managing vehicle GPS locations")
public class VehicleLocationController {

    private final VehicleLocationService vehicleLocationService;

    @Operation(summary = "Save Vehicle Location")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Location saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PostMapping
    public ResponseEntity<VehicleLocationResponse> saveLocation(
            @Valid @RequestBody VehicleLocationRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehicleLocationService.saveLocation(request));
    }

    @Operation(summary = "Get Current Vehicle Location")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Current location retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Location not found")
    })
    @GetMapping("/{vehicleId}")
    public ResponseEntity<VehicleLocationResponse> getCurrentLocation(
            @PathVariable UUID vehicleId) {

        return ResponseEntity.ok(
                vehicleLocationService.getCurrentLocation(vehicleId));
    }

    @Operation(summary = "Get Vehicle Location History")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Location history retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/{vehicleId}/history")
    public ResponseEntity<List<VehicleLocationResponse>> getLocationHistory(
            @PathVariable UUID vehicleId) {

        return ResponseEntity.ok(
                vehicleLocationService.getLocationHistory(vehicleId));
    }
}