package com.smartwaste.vehicle.controller;
import org.springframework.web.bind.annotation.RequestParam;
import com.smartwaste.vehicle.config.MessageProperties;
import com.smartwaste.vehicle.dto.ApiResponse;
import com.smartwaste.vehicle.dto.request.VehicleRequest;
import com.smartwaste.vehicle.dto.request.VehicleStatusUpdateRequest;
import com.smartwaste.vehicle.dto.response.PageResponse;
import com.smartwaste.vehicle.dto.response.VehicleResponse;
import com.smartwaste.vehicle.enums.VehicleStatus;
import com.smartwaste.vehicle.service.VehicleService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
@SecurityRequirement(name = "Bearer Authentication")
@RestController
@RequestMapping("/api/v1/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;
    private final MessageProperties messageProperties;

    public VehicleController(VehicleService vehicleService,
                             MessageProperties messageProperties) {
        this.vehicleService = vehicleService;
        this.messageProperties = messageProperties;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VehicleResponse>> createVehicle(
            @Valid @RequestBody VehicleRequest request) {

        VehicleResponse vehicle = vehicleService.createVehicle(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<VehicleResponse>builder()
                        .status(HttpStatus.CREATED.value())
                        .message(messageProperties.getVehicleCreated())
                        .data(vehicle)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VehicleResponse>> getVehicleById(
            @PathVariable UUID id) {

        VehicleResponse vehicle = vehicleService.getVehicleById(id);

        return ResponseEntity.ok(
                ApiResponse.<VehicleResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message(messageProperties.getVehicleFound())
                        .data(vehicle)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VehicleResponse>>> getAllVehicles(
    		 @RequestHeader(value = "X-Request-ID", required = false)
    	        String requestId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) VehicleStatus status,
            @RequestParam(defaultValue = "createdAt,desc") String sort) {

        System.out.println("Request ID: " + requestId);
        PageResponse<VehicleResponse> vehicles =
                vehicleService.getVehicles(page, size, status, sort);

        return ResponseEntity.ok(
                ApiResponse.<PageResponse<VehicleResponse>>builder()
                        .status(HttpStatus.OK.value())
                        .message(messageProperties.getVehicleList())
                        .data(vehicles)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VehicleResponse>> updateVehicle(
            @PathVariable UUID id,
            @Valid @RequestBody VehicleRequest request) {

        VehicleResponse vehicle = vehicleService.updateVehicle(id, request);

        return ResponseEntity.ok(
                ApiResponse.<VehicleResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message(messageProperties.getVehicleUpdated())
                        .data(vehicle)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<VehicleResponse>> updateVehicleStatus(
            @PathVariable UUID id,
            @Valid @RequestBody VehicleStatusUpdateRequest request) {

        VehicleResponse response =
                vehicleService.updateVehicleStatus(id, request);

        return ResponseEntity.ok(
                ApiResponse.<VehicleResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Vehicle status updated successfully.")
                        .data(response)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteVehicle(
            @PathVariable UUID id) {

        vehicleService.deleteVehicle(id);

        return ResponseEntity.ok(
                ApiResponse.builder()
                        .status(HttpStatus.OK.value())
                        .message(messageProperties.getVehicleDeleted())
                        .data(null)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }
}