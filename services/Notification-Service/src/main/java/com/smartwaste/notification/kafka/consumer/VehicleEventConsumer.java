package com.smartwaste.notification.kafka.consumer;
import org.slf4j.MDC;
import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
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

    private static final String CORRELATION_ID = "correlationId";

    private final NotificationService notificationService;

    @KafkaListener(
            topics = KafkaTopics.VEHICLE_EVENTS,
            groupId = "notification-group")
    public void consume(ConsumerRecord<String, VehicleEvent> record) {

        VehicleEvent event = record.value();

        String correlationId = null;

        var header = record.headers()
                .lastHeader("correlationId");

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
                    "Received Vehicle Event: vehicleId={} eventType={} correlationId={}",
                    event.getVehicleId(),
                    event.getEventType(),
                    correlationId
            );

            notificationService.handleVehicleEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }}