package com.smartwaste.tracking.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.smartwaste.tracking.dto.request.CreateLocationRequest;
import com.smartwaste.tracking.dto.response.LocationResponse;
import com.smartwaste.tracking.service.TrackingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tracking")
@RequiredArgsConstructor
@Validated
public class TrackingController {

    private final TrackingService trackingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LocationResponse updateLocation(
            @Valid @RequestBody CreateLocationRequest request) {

        return trackingService.updateLocation(request);
    }

    @GetMapping("/{vehicleId}")
    public LocationResponse getCurrentLocation(
            @PathVariable UUID vehicleId) {

        return trackingService.getCurrentLocation(vehicleId);
    }

    @GetMapping("/history/{vehicleId}")
    public List<LocationResponse> getLocationHistory(
            @PathVariable UUID vehicleId) {

        return trackingService.getLocationHistory(vehicleId);
    }
}