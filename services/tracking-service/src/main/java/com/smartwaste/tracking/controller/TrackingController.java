package com.smartwaste.tracking.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.tracking.dto.request.CreateLocationRequest;
import com.smartwaste.tracking.dto.response.LocationResponse;
import com.smartwaste.tracking.dto.response.PageResponse;
import com.smartwaste.tracking.service.TrackingService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/tracking")
@RequiredArgsConstructor
@Validated
public class TrackingController {

    private final TrackingService trackingService;

    // ==========================
    // Update Location
    // ==========================

    @PostMapping
    public ResponseEntity<LocationResponse> updateLocation(
            @Valid @RequestBody CreateLocationRequest request) {

        LocationResponse response =
                trackingService.updateLocation(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get Current Location
    // ==========================

    @GetMapping("/{vehicleId}")
    public ResponseEntity<LocationResponse> getCurrentLocation(
            @PathVariable UUID vehicleId) {

        LocationResponse response =
                trackingService.getCurrentLocation(vehicleId);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get Location History
    // ==========================
    @GetMapping("/history/{vehicleId}")
    public ResponseEntity<PageResponse<LocationResponse>> getLocationHistory(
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

        PageResponse<LocationResponse> response =
                trackingService.getLocationHistory(
                        vehicleId,
                        page,
                        size
                );

        return ResponseEntity.ok(response);
    }
 // ==========================
 // Get Current Locations by Area
 // ==========================

 @GetMapping("/areas/{areaId}/vehicles")
 public ResponseEntity<PageResponse<LocationResponse>> getCurrentLocationsByArea(
         @PathVariable UUID areaId) {

     PageResponse<LocationResponse> response =
             trackingService.getCurrentLocationsByArea(areaId);

     return ResponseEntity.ok(response);
 }
}