package com.smartwaste.notification.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleEvent;
import com.smartwaste.notification.service.NotificationService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class VehicleEventConsumer {

    private final NotificationService notificationService;

    @KafkaListener(
            topics = KafkaTopics.VEHICLE_EVENTS,
            groupId = "notification-group")
    public void consume(VehicleEvent event) {

        log.info("Received Vehicle Event: {}", event);

        notificationService.handleVehicleEvent(event);
    }
}