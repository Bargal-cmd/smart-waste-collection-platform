package com.smartwaste.common.kafka.event;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.common.kafka.enums.EventType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class DriverEvent {

    private UUID driverId;

    private String firstName;

    private String lastName;

    private String phoneNumber;

    private String licenseNumber;

    private String licenseType;

    private String status;

    private LocalDate licenseExpiryDate;

    private EventType eventType;

    private LocalDateTime eventTime;
}