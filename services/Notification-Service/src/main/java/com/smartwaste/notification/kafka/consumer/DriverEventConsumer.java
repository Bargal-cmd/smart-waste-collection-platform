package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.DriverEvent;
import com.smartwaste.notification.service.NotificationEventService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class DriverEventConsumer {

    private static final String REQUEST_ID_HEADER = "X-Request-ID";

    private final NotificationEventService notificationEventService;

    @KafkaListener(
            topics = KafkaTopics.DRIVER_EVENTS,
            groupId = KafkaConsumerGroups.NOTIFICATION
    )
    public void consume(
            ConsumerRecord<String, DriverEvent> record) {

        DriverEvent event = record.value();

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
                    "Received Driver Event: driverId={}, eventType={}, requestId={}",
                    event.getDriverId(),
                    event.getEventType(),
                    requestId
            );

            notificationEventService.processDriverEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }
}