package com.smartwaste.driver.dto.response;

import com.smartwaste.driver.enums.DriverStatus;
import com.smartwaste.driver.enums.LicenseType;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverResponse {

    private UUID id;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String licenseNumber;

    private LicenseType licenseType;

    private DriverStatus status;

    private LocalDate licenseExpiryDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}