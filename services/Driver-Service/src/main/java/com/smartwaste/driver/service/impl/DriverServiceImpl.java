package com.smartwaste.driver.service.impl;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.DriverEvent;
import com.smartwaste.driver.dto.request.DriverRequest;
import com.smartwaste.driver.dto.request.LicenseUpdateRequest;
import com.smartwaste.driver.dto.response.DriverResponse;
import com.smartwaste.driver.dto.response.PageResponse;
import com.smartwaste.driver.entity.Driver;
import com.smartwaste.driver.exception.DuplicateResourceException;
import com.smartwaste.driver.exception.ResourceNotFoundException;
import com.smartwaste.driver.kafka.producer.DriverEventProducer;
import com.smartwaste.driver.mapper.DriverMapper;
import com.smartwaste.driver.repository.DriverRepository;
import com.smartwaste.driver.service.DriverService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class DriverServiceImpl implements DriverService {

    private final DriverRepository driverRepository;
    private final DriverEventProducer producer;
    private final DriverMapper driverMapper;

    @Override
    public DriverResponse createDriver(DriverRequest request) {

        if (driverRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            throw new DuplicateResourceException("Phone number already exists.");
        }

        if (driverRepository.existsByLicenseNumber(request.getLicenseNumber())) {
            throw new DuplicateResourceException("License number already exists.");
        }

        Driver driver = driverMapper.toEntity(request);

        Driver savedDriver = driverRepository.save(driver);

        log.info("Driver saved successfully. ID={}", savedDriver.getId());

        producer.publish(buildEvent(savedDriver, EventType.DRIVER_CREATED));

        log.info("Driver Created Event Published.");

        return driverMapper.toResponse(savedDriver);
    }

    @Override
    @Transactional(readOnly = true)
    public DriverResponse getDriverById(UUID id) {
        return driverMapper.toResponse(findDriver(id));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<DriverResponse> getAllDrivers(
            int page,
            int size,
            String sort) {

        Pageable pageable = createPageable(page, size, sort);

        Page<Driver> driverPage =
                driverRepository.findAll(pageable);

        List<DriverResponse> content =
                driverPage.getContent()
                        .stream()
                        .map(driverMapper::toResponse)
                        .toList();

        return PageResponse.<DriverResponse>builder()
                .content(content)
                .page(driverPage.getNumber())
                .size(driverPage.getSize())
                .totalElements(driverPage.getTotalElements())
                .totalPages(driverPage.getTotalPages())
                .first(driverPage.isFirst())
                .last(driverPage.isLast())
                .build();
    }

    @Override
    public DriverResponse updateDriver(UUID id, DriverRequest request) {

        Driver driver = findDriver(id);

        validatePhoneNumber(request.getPhoneNumber(), id);
        validateLicenseNumber(request.getLicenseNumber(), id);

        driverMapper.updateEntity(request, driver);

        Driver updatedDriver = driverRepository.save(driver);

        producer.publish(buildEvent(updatedDriver, EventType.DRIVER_UPDATED));

        return driverMapper.toResponse(updatedDriver);
    }

    @Override
    public DriverResponse updateLicense(UUID id, LicenseUpdateRequest request) {

        Driver driver = findDriver(id);

        validateLicenseNumber(request.getLicenseNumber(), id);

        driver.setLicenseNumber(request.getLicenseNumber());
        driver.setLicenseType(request.getLicenseType());
        driver.setLicenseExpiryDate(request.getLicenseExpiryDate());

        Driver updatedDriver = driverRepository.save(driver);

        producer.publish(buildEvent(updatedDriver, EventType.LICENSE_UPDATED));

        return driverMapper.toResponse(updatedDriver);
    }

    @Override
    public void deleteDriver(UUID id) {

        Driver driver = findDriver(id);

        producer.publish(buildEvent(driver, EventType.DRIVER_DELETED));

        driverRepository.delete(driver);
    }

    private Driver findDriver(UUID id) {
        return driverRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Driver not found with id: " + id));
    }

    private void validatePhoneNumber(String phoneNumber, UUID driverId) {

        driverRepository.findByPhoneNumber(phoneNumber)
                .ifPresent(existing -> {
                    if (driverId == null || !existing.getId().equals(driverId)) {
                        throw new DuplicateResourceException("Phone number already exists.");
                    }
                });
    }

    private void validateLicenseNumber(String licenseNumber, UUID driverId) {

        driverRepository.findByLicenseNumber(licenseNumber)
                .ifPresent(existing -> {
                    if (driverId == null || !existing.getId().equals(driverId)) {
                        throw new DuplicateResourceException("License number already exists.");
                    }
                });
    }

    private DriverEvent buildEvent(Driver driver, EventType eventType) {

        return DriverEvent.builder()
                .driverId(driver.getId())
                .firstName(driver.getFirstName())
                .lastName(driver.getLastName())
                .phoneNumber(driver.getPhoneNumber())
                .licenseNumber(driver.getLicenseNumber())
                .licenseType(driver.getLicenseType().name())
                .status(driver.getStatus().name())
                .licenseExpiryDate(driver.getLicenseExpiryDate())
                .eventType(eventType)
                .eventTime(LocalDateTime.now())
                .build();
    }
    private Pageable createPageable(
            int page,
            int size,
            String sort) {

        String[] sortParts = sort.split(",");

        String property = sortParts[0];

        Sort.Direction direction =
                sortParts.length > 1
                        ? Sort.Direction.fromString(sortParts[1])
                        : Sort.Direction.ASC;

        return PageRequest.of(
                page,
                size,
                Sort.by(direction, property)
        );
    }
}