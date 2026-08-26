package com.smartwaste.driver.service;

import java.util.UUID;

import com.smartwaste.driver.dto.request.DriverRequest;
import com.smartwaste.driver.dto.request.LicenseUpdateRequest;
import com.smartwaste.driver.dto.response.DriverResponse;
import com.smartwaste.driver.dto.response.PageResponse;


public interface DriverService {

    DriverResponse createDriver(
            DriverRequest request);

    DriverResponse getDriverById(
            UUID id);

    PageResponse<DriverResponse> getAllDrivers(
            int page,
            int size,
            String sort);

    DriverResponse updateDriver(
            UUID id,
            DriverRequest request);

    DriverResponse updateLicense(
            UUID id,
            LicenseUpdateRequest request);

    void deleteDriver(UUID id);
}