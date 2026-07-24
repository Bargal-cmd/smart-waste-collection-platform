package com.smartwaste.common.kafka.event;

import java.time.LocalDateTime;
import java.util.UUID;

import com.smartwaste.common.kafka.enums.EventType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleEvent {

    private UUID vehicleId;

    private String vehicleNumber;

    private String vehicleType;

    private String vehicleStatus;

    private UUID driverId;

    private EventType eventType;

    private LocalDateTime eventTime;
}