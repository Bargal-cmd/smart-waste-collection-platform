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
public class VehicleLocationEvent {

    private UUID vehicleId;
    
    private UUID eventId;
    
    private Double latitude;

    private Double longitude;

    private Double speed;

    private Double heading;

    private EventType eventType;

    private LocalDateTime eventTime;
}