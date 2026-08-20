package com.smartwaste.driver.controller;

import com.smartwaste.driver.dto.request.DriverRequest;
import com.smartwaste.driver.dto.request.LicenseUpdateRequest;
import com.smartwaste.driver.dto.response.DriverResponse;
import com.smartwaste.driver.service.DriverService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@SecurityRequirement(name = "Bearer Authentication")
@RequestMapping("/api/v1/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverService driverService;

    @PostMapping
    public ResponseEntity<DriverResponse> createDriver(
            @Valid @RequestBody DriverRequest request) {

        DriverResponse response = driverService.createDriver(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DriverResponse> getDriverById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(driverService.getDriverById(id));
    }

    @GetMapping
    public ResponseEntity<List<DriverResponse>> getAllDrivers() {

        return ResponseEntity.ok(driverService.getAllDrivers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<DriverResponse> updateDriver(
            @PathVariable UUID id,
            @Valid @RequestBody DriverRequest request) {

        return ResponseEntity.ok(driverService.updateDriver(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDriver(
            @PathVariable UUID id) {

        driverService.deleteDriver(id);

        return ResponseEntity.noContent().build();
    }
    @PatchMapping("/{id}/license")
    public ResponseEntity<DriverResponse> updateLicense(
            @PathVariable UUID id,
            @Valid @RequestBody LicenseUpdateRequest request) {

        return ResponseEntity.ok(driverService.updateLicense(id, request));
    }
}