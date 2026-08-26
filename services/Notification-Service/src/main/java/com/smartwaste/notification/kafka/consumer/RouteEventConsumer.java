package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RouteEvent;
import com.smartwaste.notification.service.NotificationEventService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class RouteEventConsumer {

    private static final String REQUEST_ID_HEADER = "X-Request-ID";

    private final NotificationEventService notificationEventService;

    @KafkaListener(
            topics = KafkaTopics.ROUTE_EVENTS,
            groupId = KafkaConsumerGroups.NOTIFICATION
    )
    public void consume(
            ConsumerRecord<String, RouteEvent> record) {

        RouteEvent event = record.value();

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
                    "Received Route Event: routeId={}, " +
                    "routeCode={}, eventType={}, requestId={}",
                    event.getRouteId(),
                    event.getRouteCode(),
                    event.getEventType(),
                    requestId
            );

            notificationEventService.processRouteEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }
}