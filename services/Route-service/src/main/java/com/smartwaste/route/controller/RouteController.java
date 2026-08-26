package com.smartwaste.route.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartwaste.route.dto.request.CreateRouteRequest;
import com.smartwaste.route.dto.request.UpdateRouteRequest;
import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.dto.response.RouteResponse;
import com.smartwaste.route.service.RouteService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/routes")
@RequiredArgsConstructor
@Validated
public class RouteController {

    private final RouteService routeService;

    // ==========================
    // Create Route
    // ==========================

    @PostMapping
    public ResponseEntity<RouteResponse> createRoute(
            @Valid @RequestBody CreateRouteRequest request) {

        RouteResponse response =
                routeService.createRoute(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get Route By ID
    // ==========================

    @GetMapping("/{id}")
    public ResponseEntity<RouteResponse> getRouteById(
            @PathVariable UUID id) {

        RouteResponse response =
                routeService.getRouteById(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get All Routes
    // ==========================

    @GetMapping
    public ResponseEntity<PageResponse<RouteResponse>> getAllRoutes(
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

            @RequestParam(defaultValue = "createdAt,desc")
            String sort) {

        PageResponse<RouteResponse> response =
                routeService.getAllRoutes(
                        page,
                        size,
                        sort
                );

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Update Route
    // ==========================

    @PutMapping("/{id}")
    public ResponseEntity<RouteResponse> updateRoute(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateRouteRequest request) {

        RouteResponse response =
                routeService.updateRoute(id, request);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Delete Route
    // ==========================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRoute(
            @PathVariable UUID id) {

        routeService.deleteRoute(id);

        return ResponseEntity.noContent().build();
    }
}