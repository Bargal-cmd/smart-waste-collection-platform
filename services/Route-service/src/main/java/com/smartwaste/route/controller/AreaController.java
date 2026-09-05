package com.smartwaste.route.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.smartwaste.route.dto.request.CreateAreaRequest;
import com.smartwaste.route.dto.request.UpdateAreaRequest;
import com.smartwaste.route.dto.response.AreaResponse;
import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.service.AreaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/areas")
@RequiredArgsConstructor
public class AreaController {

    private final AreaService areaService;

    @PostMapping
    public ResponseEntity<AreaResponse> createArea(
            @Valid @RequestBody CreateAreaRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(areaService.createArea(request));
    }

    @GetMapping
    public ResponseEntity<PageResponse<AreaResponse>> getAllAreas(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                areaService.getAllAreas(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AreaResponse> getAreaById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                areaService.getAreaById(id));
    }

    @GetMapping("/corporation/{corporationId}")
    public ResponseEntity<PageResponse<AreaResponse>> getAreasByCorporation(
            @PathVariable UUID corporationId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                areaService.getAreasByCorporation(
                        corporationId, page, size));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AreaResponse> updateArea(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateAreaRequest request) {

        return ResponseEntity.ok(
                areaService.updateArea(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArea(
            @PathVariable UUID id) {

        areaService.deleteArea(id);

        return ResponseEntity.noContent().build();
    }
}