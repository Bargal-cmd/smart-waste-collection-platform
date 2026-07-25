package com.smartwaste.notification.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class VehicleLocationEventConsumer {

    @KafkaListener(
            topics = KafkaTopics.VEHICLE_LOCATION,
            groupId = "notification-group")
    public void consume(VehicleLocationEvent event) {

        log.info("Received Vehicle Location Event: {}", event);

        // Future: overspeed alerts, geofence alerts, etc.
    }
}