package com.smartwaste.notification.kafka.consumer;

import java.time.LocalDateTime;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.notification.entity.Notification;
import com.smartwaste.notification.enums.NotificationStatus;
import com.smartwaste.notification.enums.NotificationType;
import com.smartwaste.notification.repository.NotificationRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class VehicleLocationConsumer {

    private final NotificationRepository notificationRepository;

    @KafkaListener(
            topics = KafkaTopics.VEHICLE_LOCATION,
            groupId = "notification-group")
    public void consume(VehicleLocationEvent event) {

        log.info("Received Vehicle Location Event : {}", event);

        Notification notification = Notification.builder()
                .title("Vehicle Location Updated")
                .message("Vehicle " + event.getVehicleId() + " location updated.")
                .type(NotificationType.VEHICLE)
                .status(NotificationStatus.UNREAD)
                .createdAt(LocalDateTime.now())
                .build();

        notificationRepository.save(notification);

        log.info("Notification saved successfully.");
    }
}