package com.smartwaste.tracking.kafka.mapper;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.tracking.entity.VehicleLocation;

@Component
public class VehicleLocationEventMapper {

    public VehicleLocationEvent toEvent(
            VehicleLocation location,
            EventType eventType) {

        return VehicleLocationEvent.builder()
                .eventId(UUID.randomUUID())
                .vehicleId(location.getVehicleId())
                .latitude(location.getLatitude())
                .longitude(location.getLongitude())
                .speed(location.getSpeed())
                .heading(location.getHeading())
                .eventType(eventType)
                .eventTime(LocalDateTime.now())
                .build();
    }
}