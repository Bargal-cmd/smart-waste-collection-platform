package com.smartwaste.vehicle.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.request.VehicleStatusUpdateRequest;
import com.smartwaste.vehicle.dto.response.PageResponse;
import com.smartwaste.vehicle.dto.response.VehicleResponse;
import com.smartwaste.vehicle.enums.VehicleStatus;
import com.smartwaste.vehicle.service.VehicleService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    // ==========================
    // Create Vehicle
    // ==========================

    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(
            @Valid @RequestBody VehicleRequest request) {

        VehicleResponse response =
                vehicleService.createVehicle(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get Vehicle By ID
    // ==========================

    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> getVehicleById(
            @PathVariable UUID id) {

        VehicleResponse response =
                vehicleService.getVehicleById(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get Vehicles
    // ==========================

    @GetMapping
    public ResponseEntity<PageResponse<VehicleResponse>> getAllVehicles(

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
            int size,

            @RequestParam(required = false)
            VehicleStatus status,

            @RequestParam(defaultValue = "createdAt,desc")
            String sort) {

        PageResponse<VehicleResponse> response =
                vehicleService.getVehicles(
                        page,
                        size,
                        status,
                        sort
                );

        return ResponseEntity.ok(response);
    }
    // ==========================
    // Update Vehicle Status
    // ==========================

    @PatchMapping("/{id}/status")
    public ResponseEntity<VehicleResponse> updateVehicleStatus(
            @PathVariable UUID id,
            @Valid @RequestBody VehicleStatusUpdateRequest request) {

        VehicleResponse response =
                vehicleService.updateVehicleStatus(id, request);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Delete Vehicle
    // ==========================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVehicle(
            @PathVariable UUID id) {

        vehicleService.deleteVehicle(id);

        return ResponseEntity.noContent().build();
    }
}