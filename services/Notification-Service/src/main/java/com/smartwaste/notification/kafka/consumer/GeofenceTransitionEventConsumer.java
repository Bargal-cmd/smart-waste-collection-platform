package com.smartwaste.notification.kafka.consumer;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.geofence.GeofenceTransitionEvent;
import com.smartwaste.notification.service.NotificationEventService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class GeofenceTransitionEventConsumer {

    private static final String CORRELATION_ID_HEADER =
            "correlationId";
    private final NotificationEventService notificationEventService;

    @KafkaListener(
            topics = KafkaTopics.GEOFENCE_TRANSITION_EVENTS,
            groupId = KafkaConsumerGroups.NOTIFICATION_GEOFENCE,
            containerFactory =
                    "geofenceTransitionKafkaListenerContainerFactory"
    )
    public void consume(
            ConsumerRecord<String, GeofenceTransitionEvent> record) {

        GeofenceTransitionEvent event = record.value();

        String correlationId = null;

        var header = record.headers()
                .lastHeader(CORRELATION_ID_HEADER);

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
                    "Received Geofence Transition Event: " +
                    "vehicleId={}, geofenceId={}, " +
                    "eventType={}, distance={}, " +
                    "eventTime={}, correlationId={}",
                    event.getVehicleId(),
                    event.getGeofenceId(),
                    event.getEventType(),
                    event.getDistance(),
                    event.getEventTime(),
                    correlationId
            );

            notificationEventService
                    .processGeofenceTransitionEvent(event);

        } catch (Exception ex) {

            log.error(
                    "Failed to process Geofence Transition Event: " +
                    "eventId={}, vehicleId={}, geofenceId={}, " +
                    "eventType={}, correlationId={}",
                    event.getEventId(),
                    event.getVehicleId(),
                    event.getGeofenceId(),
                    event.getEventType(),
                    correlationId,
                    ex
            );

            throw ex;

        } finally {
            MDC.remove("requestId");
        }
    }
}