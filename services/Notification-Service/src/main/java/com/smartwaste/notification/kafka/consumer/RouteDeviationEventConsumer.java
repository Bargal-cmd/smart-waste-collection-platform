package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RouteDeviationEvent;
import com.smartwaste.notification.service.NotificationEventService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class RouteDeviationEventConsumer {

    private static final String CORRELATION_ID_HEADER =
            "correlationId";

    private final NotificationEventService notificationEventService;

    @KafkaListener(
            topics = KafkaTopics.ROUTE_DEVIATION_EVENTS,
            groupId = KafkaConsumerGroups.NOTIFICATION_ROUTE_DEVIATION,
            containerFactory = "routeDeviationKafkaListenerContainerFactory"
    )
    public void consume(
            ConsumerRecord<String, RouteDeviationEvent> record) {

        RouteDeviationEvent event = record.value();

        String correlationId = null;

        var header =
                record.headers().lastHeader(
                        CORRELATION_ID_HEADER
                );

        if (header != null) {
            correlationId = new String(
                    header.value(),
                    StandardCharsets.UTF_8
            );
        }

        try {

            if (correlationId != null
                    && !correlationId.isBlank()) {

                MDC.put("requestId", correlationId);
            }

            log.info(
                    "Received Route Deviation Event: vehicleId={}, routeId={}, distanceFromRoute={}m, threshold={}m, eventId={}, correlationId={}",
                    event.getVehicleId(),
                    event.getRouteId(),
                    event.getDistanceFromRoute(),
                    event.getDeviationThreshold(),
                    event.getEventId(),
                    correlationId
            );

            notificationEventService
                    .processRouteDeviationEvent(event);

        } catch (Exception ex) {

            log.error(
                    "Failed to process Route Deviation Event: eventId={}, vehicleId={}, routeId={}, correlationId={}",
                    event.getEventId(),
                    event.getVehicleId(),
                    event.getRouteId(),
                    correlationId,
                    ex
            );

            throw ex;

        } finally {

            MDC.remove("requestId");
        }
    }
}