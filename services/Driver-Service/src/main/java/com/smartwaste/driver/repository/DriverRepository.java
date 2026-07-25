package com.smartwaste.driver.repository;

import com.smartwaste.driver.entity.Driver;
import com.smartwaste.driver.enums.DriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DriverRepository extends JpaRepository<Driver, UUID> {

    /**
     * Check if phone number already exists.
     */
    boolean existsByPhoneNumber(String phoneNumber);

    /**
     * Check if license number already exists.
     */
    boolean existsByLicenseNumber(String licenseNumber);

    /**
     * Find driver by license number.
     */
    Optional<Driver> findByLicenseNumber(String licenseNumber);

    /**
     * Find driver by phone number.
     */
    Optional<Driver> findByPhoneNumber(String phoneNumber);

    /**
     * Get all drivers with a particular status.
     */
    List<Driver> findByStatus(DriverStatus status);

}