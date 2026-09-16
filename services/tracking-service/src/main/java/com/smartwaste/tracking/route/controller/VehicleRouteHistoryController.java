package com.smartwaste.tracking.route.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.smartwaste.tracking.dto.response.PageResponse;
import com.smartwaste.tracking.route.dto.RouteHistoryPointResponse;
import com.smartwaste.tracking.route.dto.VehicleRouteHistoryResponse;
import com.smartwaste.tracking.route.service.VehicleRouteHistoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/route-history")
@RequiredArgsConstructor
public class VehicleRouteHistoryController {

    private final VehicleRouteHistoryService historyService;

    @GetMapping("/vehicle/{vehicleId}")
    public ResponseEntity<PageResponse<VehicleRouteHistoryResponse>>
            getByVehicleId(
                    @PathVariable UUID vehicleId,
                    @RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "20") int size) {

        return ResponseEntity.ok(
                historyService.getByVehicleId(
                        vehicleId,
                        page,
                        size
                )
        );
    }

    @GetMapping("/route/{routeId}")
    public ResponseEntity<PageResponse<VehicleRouteHistoryResponse>>
            getByRouteId(
                    @PathVariable UUID routeId,
                    @RequestParam(defaultValue = "0") int page,
                    @RequestParam(defaultValue = "20") int size) {

        return ResponseEntity.ok(
                historyService.getByRouteId(
                        routeId,
                        page,
                        size
                )
        );
    }

    @GetMapping("/vehicle/{vehicleId}/range")
    public ResponseEntity<PageResponse<VehicleRouteHistoryResponse>>
            getByVehicleAndTimeRange(
                    @PathVariable UUID vehicleId,

                    @RequestParam
                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                    LocalDateTime start,

                    @RequestParam
                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                    LocalDateTime end,

                    @RequestParam(defaultValue = "0") int page,

                    @RequestParam(defaultValue = "20") int size) {

        return ResponseEntity.ok(
                historyService.getByVehicleAndTimeRange(
                        vehicleId,
                        start,
                        end,
                        page,
                        size
                )
        );
    }
    @GetMapping("/vehicle/{vehicleId}/playback")
    public ResponseEntity<PageResponse<RouteHistoryPointResponse>> getPlayback(
            @PathVariable UUID vehicleId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {

        return ResponseEntity.ok(
                historyService.getPlayback(
                        vehicleId,
                        page,
                        size
                )
        );
    }
}