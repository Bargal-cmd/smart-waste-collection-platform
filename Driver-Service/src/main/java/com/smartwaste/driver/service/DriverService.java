package com.smartwaste.driver.service;

import com.smartwaste.driver.dto.request.DriverRequest;
import com.smartwaste.driver.dto.request.LicenseUpdateRequest;
import com.smartwaste.driver.dto.response.DriverResponse;

import java.util.List;
import java.util.UUID;

public interface DriverService {

    DriverResponse createDriver(DriverRequest request);

    DriverResponse getDriverById(UUID id);

    List<DriverResponse> getAllDrivers();

    DriverResponse updateDriver(UUID id, DriverRequest request);
    
    DriverResponse updateLicense(UUID id, LicenseUpdateRequest request);

    void deleteDriver(UUID id);
}