package com.smartwaste.driver.mapper;

import com.smartwaste.driver.dto.request.DriverRequest;
import com.smartwaste.driver.dto.response.DriverResponse;
import com.smartwaste.driver.entity.Driver;
import org.springframework.stereotype.Component;

@Component
public class DriverMapper {

    // Request DTO -> Entity
    public Driver toEntity(DriverRequest request) {

        return Driver.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phoneNumber(request.getPhoneNumber())
                .licenseNumber(request.getLicenseNumber())
                .licenseType(request.getLicenseType())
                .status(request.getStatus())
                .licenseExpiryDate(request.getLicenseExpiryDate())
                .build();
    }

    // Entity -> Response DTO
    public DriverResponse toResponse(Driver driver) {

        return DriverResponse.builder()
                .id(driver.getId())
                .firstName(driver.getFirstName())
                .lastName(driver.getLastName())
                .phoneNumber(driver.getPhoneNumber())
                .licenseNumber(driver.getLicenseNumber())
                .licenseType(driver.getLicenseType())
                .status(driver.getStatus())
                .licenseExpiryDate(driver.getLicenseExpiryDate())
                .createdAt(driver.getCreatedAt())
                .updatedAt(driver.getUpdatedAt())
                .build();
    }

    // Update Existing Entity
    public void updateEntity(DriverRequest request, Driver driver) {

        driver.setFirstName(request.getFirstName());
        driver.setLastName(request.getLastName());
        driver.setPhoneNumber(request.getPhoneNumber());
        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setLicenseType(request.getLicenseType());
        driver.setStatus(request.getStatus());
        driver.setLicenseExpiryDate(request.getLicenseExpiryDate());
    }
}