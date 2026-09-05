package com.smartwaste.route.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.smartwaste.route.dto.request.CreateCorporationRequest;
import com.smartwaste.route.dto.request.UpdateCorporationRequest;
import com.smartwaste.route.dto.response.CorporationResponse;
import com.smartwaste.route.dto.response.PageResponse;
import com.smartwaste.route.service.CorporationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/corporations")
@RequiredArgsConstructor
public class CorporationController {

    private final CorporationService corporationService;

    @PostMapping
    public ResponseEntity<CorporationResponse> createCorporation(
            @Valid @RequestBody CreateCorporationRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(corporationService.createCorporation(request));
    }

    @GetMapping
    public ResponseEntity<PageResponse<CorporationResponse>> getAllCorporations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(
                corporationService.getAllCorporations(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CorporationResponse> getCorporationById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                corporationService.getCorporationById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CorporationResponse> updateCorporation(
            @PathVariable UUID id,
            @Valid @RequestBody UpdateCorporationRequest request) {

        return ResponseEntity.ok(
                corporationService.updateCorporation(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCorporation(
            @PathVariable UUID id) {

        corporationService.deleteCorporation(id);

        return ResponseEntity.noContent().build();
    }
}