package com.smartwaste.route.routepoint.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.smartwaste.route.routepoint.dto.CreateRoutePointRequest;
import com.smartwaste.route.routepoint.dto.RoutePointResponse;
import com.smartwaste.route.routepoint.service.RoutePointService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/routes")
@RequiredArgsConstructor
public class RoutePointController {

    private final RoutePointService routePointService;

    @PostMapping("/{routeId}/points")
    public ResponseEntity<RoutePointResponse> addPoint(
            @PathVariable UUID routeId,
            @Valid @RequestBody CreateRoutePointRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        routePointService.addPoint(
                                routeId,
                                request
                        )
                );
    }

    @GetMapping("/{routeId}/points")
    public ResponseEntity<List<RoutePointResponse>> getRoutePoints(
            @PathVariable UUID routeId) {

        return ResponseEntity.ok(
                routePointService.getRoutePoints(routeId)
        );
    }

    @DeleteMapping("/points/{pointId}")
    public ResponseEntity<Void> deletePoint(
            @PathVariable UUID pointId) {

        routePointService.deletePoint(pointId);

        return ResponseEntity.noContent().build();
    }
}