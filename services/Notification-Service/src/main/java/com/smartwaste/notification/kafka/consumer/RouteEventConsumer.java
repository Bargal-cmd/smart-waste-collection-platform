package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RouteEvent;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class RouteEventConsumer {

    private static final String CORRELATION_ID = "correlationId";

    @KafkaListener(
            topics = KafkaTopics.ROUTE_EVENTS,
            groupId = "notification-group")
    public void consumeRouteEvent(
            ConsumerRecord<String, RouteEvent> record) {

        RouteEvent event = record.value();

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
                    "Received Route Event: event={} correlationId={}",
                    event,
                    correlationId
            );

            // TODO:
            // Convert RouteEvent -> Notification entity
            // Save notification
            // Send WebSocket/Push notification (future)

        } finally {
            MDC.remove("requestId");
        }
    }
}