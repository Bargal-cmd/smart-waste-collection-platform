package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleEvent;
import com.smartwaste.notification.service.NotificationEventService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class VehicleEventConsumer {

    private static final String REQUEST_ID_HEADER = "X-Request-ID";

    private final NotificationEventService notificationEventService;

    @KafkaListener(
            topics = KafkaTopics.VEHICLE_EVENTS,
            groupId = KafkaConsumerGroups.NOTIFICATION
    )
    public void consume(
            ConsumerRecord<String, VehicleEvent> record) {

        VehicleEvent event = record.value();

        String requestId = null;

        var header = record.headers()
                .lastHeader(REQUEST_ID_HEADER);

        if (header != null) {
            requestId = new String(
                    header.value(),
                    StandardCharsets.UTF_8
            );
        }

        try {

            if (requestId != null && !requestId.isBlank()) {
                MDC.put("requestId", requestId);
            }

            log.info(
                    "Received Vehicle Event: vehicleId={}, eventType={}, requestId={}",
                    event.getVehicleId(),
                    event.getEventType(),
                    requestId
            );

            notificationEventService.processVehicleEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }
}