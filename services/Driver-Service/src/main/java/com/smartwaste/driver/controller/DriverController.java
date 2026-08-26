package com.smartwaste.driver.controller;

import java.util.List;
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

import com.smartwaste.driver.dto.request.DriverRequest;
import com.smartwaste.driver.dto.request.LicenseUpdateRequest;
import com.smartwaste.driver.dto.response.DriverResponse;
import com.smartwaste.driver.dto.response.PageResponse;
import com.smartwaste.driver.service.DriverService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    // ==========================
    // Create
    // ==========================

    @PostMapping
    public ResponseEntity<DriverResponse> createDriver(
            @Valid @RequestBody DriverRequest request) {

        DriverResponse response =
                driverService.createDriver(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // ==========================
    // Get By ID
    // ==========================

    @GetMapping("/{id}")
    public ResponseEntity<DriverResponse> getDriverById(
            @PathVariable UUID id) {

        DriverResponse response =
                driverService.getDriverById(id);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Get All
    // ==========================

    @GetMapping
    public ResponseEntity<PageResponse<DriverResponse>> getAllDrivers(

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

        PageResponse<DriverResponse> response =
                driverService.getAllDrivers(
                        page,
                        size,
                        sort
                );

        return ResponseEntity.ok(response);
    }
    // ==========================
    // Update
    // ==========================

    @PutMapping("/{id}")
    public ResponseEntity<DriverResponse> updateDriver(
            @PathVariable UUID id,
            @Valid @RequestBody DriverRequest request) {

        DriverResponse response =
                driverService.updateDriver(id, request);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Update License
    // ==========================

    @PatchMapping("/{id}/license")
    public ResponseEntity<DriverResponse> updateLicense(
            @PathVariable UUID id,
            @Valid @RequestBody LicenseUpdateRequest request) {

        DriverResponse response =
                driverService.updateLicense(id, request);

        return ResponseEntity.ok(response);
    }

    // ==========================
    // Delete
    // ==========================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(
            @PathVariable UUID id) {

        driverService.deleteDriver(id);

        return ResponseEntity.noContent().build();
    }
}