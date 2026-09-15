package com.smartwaste.tracking.geofence.kafka;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.geofence.RouteGeofenceEvent;
import com.smartwaste.tracking.geofence.RouteGeofenceCache;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class RouteGeofenceEventConsumer {

    private static final String CORRELATION_ID_HEADER = "correlationId";

    private final RouteGeofenceCache  routeGeofenceCache;

    @KafkaListener(
            topics = KafkaTopics.ROUTE_GEOFENCE_EVENTS,
            groupId = KafkaConsumerGroups.TRACKING_ROUTE_GEOFENCE,
            containerFactory = "routeGeofenceEventKafkaListenerContainerFactory"
    )
    public void consume(
            ConsumerRecord<String, RouteGeofenceEvent> record) {

        RouteGeofenceEvent event = record.value();

        String correlationId = null;

        var header =
                record.headers().lastHeader(CORRELATION_ID_HEADER);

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
                    "Received Route-Geofence Event: routeId={}, geofenceId={}, eventType={}, correlationId={}",
                    event.getRouteId(),
                    event.getGeofenceId(),
                    event.getEventType(),
                    correlationId
            );

            processEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }

    private void processEvent(RouteGeofenceEvent event) {

        if (event.getEventType() == null) {

            log.warn(
                    "Received Route-Geofence event without eventType: routeId={}, geofenceId={}",
                    event.getRouteId(),
                    event.getGeofenceId()
            );

            return;
        }

        switch (event.getEventType()) {

            case ASSIGNED -> {

                routeGeofenceCache.addGeofence(
                        event.getRouteId(),
                        event.getGeofenceId()
                );

                log.info(
                        "Geofence assigned to route cache: routeId={}, geofenceId={}",
                        event.getRouteId(),
                        event.getGeofenceId()
                );
            }

            case UNASSIGNED -> {

                routeGeofenceCache.removeGeofence(
                        event.getRouteId(),
                        event.getGeofenceId()
                );

                log.info(
                        "Geofence removed from route cache: routeId={}, geofenceId={}",
                        event.getRouteId(),
                        event.getGeofenceId()
                );
            }

            default -> log.debug(
                    "Ignoring unsupported Route-Geofence event: eventType={}",
                    event.getEventType()
            );
        }
    }
}