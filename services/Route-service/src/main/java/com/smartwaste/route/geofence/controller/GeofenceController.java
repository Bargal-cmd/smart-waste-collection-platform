package com.smartwaste.route.geofence.controller;

import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.geofence.dto.CreateGeofenceRequest;
import com.smartwaste.route.geofence.dto.GeofenceResponse;
import com.smartwaste.route.geofence.dto.UpdateGeofenceRequest;
import com.smartwaste.route.geofence.service.GeofenceService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/geofences")
@RequiredArgsConstructor
@Validated
public class GeofenceController {

    private final GeofenceService geofenceService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GeofenceResponse createGeofence(
            @Valid @RequestBody CreateGeofenceRequest request) {

        return geofenceService.createGeofence(request);
    }

    @GetMapping("/{id}")
    public GeofenceResponse getGeofenceById(
            @PathVariable UUID id) {

        return geofenceService.getGeofenceById(id);
    }

    @GetMapping
    public PageResponse<GeofenceResponse> getAllGeofences(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return geofenceService.getAllGeofences(page, size);
    }
    @PutMapping("/{id}")
    public GeofenceResponse updateGeofence(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateGeofenceRequest request) {

        return geofenceService.updateGeofence(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGeofence(
            @PathVariable UUID id) {

        geofenceService.deleteGeofence(id);
    }
}