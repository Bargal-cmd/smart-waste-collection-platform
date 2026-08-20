package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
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

    private static final String CORRELATION_ID = "correlationId";

    private final NotificationRepository notificationRepository;

    @KafkaListener(
            topics = KafkaTopics.VEHICLE_LOCATION,
            groupId = "notification-group")
    public void consume(
            ConsumerRecord<String, VehicleLocationEvent> record) {

        VehicleLocationEvent event = record.value();

        String correlationId = null;

        var header = record.headers()
                .lastHeader(CORRELATION_ID);

        if (header != null) {
            correlationId = new String(
                    header.value(),
                    StandardCharsets.UTF_8
            );
        }

        try {

            if (correlationId != null && !correlationId.isBlank()) {
                MDC.put("requestId", correlationId);
            }

            log.info(
                    "Received Vehicle Location Event: event={} correlationId={}",
                    event,
                    correlationId
            );

            Notification notification = Notification.builder()
                    .title("Vehicle Location Updated")
                    .message(
                            "Vehicle "
                            + event.getVehicleId()
                            + " location updated."
                    )
                    .type(NotificationType.VEHICLE)
                    .status(NotificationStatus.UNREAD)
                    .createdAt(LocalDateTime.now())
                    .build();

            notificationRepository.save(notification);

            log.info("Notification saved successfully.");

        } finally {
            MDC.remove("requestId");
        }
    }
}