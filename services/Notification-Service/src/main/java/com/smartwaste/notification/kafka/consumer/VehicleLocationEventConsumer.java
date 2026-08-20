package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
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

    private static final String CORRELATION_ID = "correlationId";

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

            // Future:
            // overspeed alerts
            // geofence alerts
            // etc.

        } finally {
            MDC.remove("requestId");
        }
    }
}