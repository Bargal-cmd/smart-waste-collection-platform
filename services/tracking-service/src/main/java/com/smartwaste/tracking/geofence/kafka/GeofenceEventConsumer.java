package com.smartwaste.tracking.geofence.kafka;

import java.nio.charset.StandardCharsets;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.MDC;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.enums.EventType;
import com.smartwaste.common.kafka.geofence.GeofenceEvent;
import com.smartwaste.tracking.geofence.GeofenceCache;
import com.smartwaste.tracking.geofence.model.GeofenceData;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class GeofenceEventConsumer {

    private static final String CORRELATION_ID_HEADER = "correlationId";

    private final GeofenceCache geofenceCache;
    @PostConstruct
    public void init() {
        log.info("========== GEOFENCE CONSUMER BEAN CREATED ==========");
    }
    @KafkaListener(
        topics = KafkaTopics.GEOFENCE_EVENTS,
        groupId = KafkaConsumerGroups.TRACKING_GEOFENCE
    )
    public void consume(ConsumerRecord<String, GeofenceEvent> record) {

        GeofenceEvent event = record.value();

        String correlationId = null;

        var header = record.headers().lastHeader(CORRELATION_ID_HEADER);

        if (header != null) {
            correlationId =
                    new String(header.value(), StandardCharsets.UTF_8);
        }

        try {

            if (correlationId != null && !correlationId.isBlank()) {
                MDC.put("requestId", correlationId);
            }

            log.info(
                "Received Geofence Event: geofenceId={}, name={}, eventType={}, correlationId={}",
                event.getGeofenceId(),
                event.getName(),
                event.getEventType(),
                correlationId
            );

            processEvent(event);

        } finally {
            MDC.remove("requestId");
        }
    }

    private void processEvent(GeofenceEvent event) {

        if (event.getEventType() == null) {
            log.warn(
                "Received Geofence event without eventType: geofenceId={}",
                event.getGeofenceId()
            );
            return;
        }

        switch (event.getEventType()) {

            case GEOFENCE_CREATED, GEOFENCE_UPDATED -> {

                GeofenceData geofence = GeofenceData.builder()
                        .id(event.getGeofenceId())
                        .name(event.getName())
                        .latitude(event.getLatitude())
                        .longitude(event.getLongitude())
                        .radius(event.getRadius())
                        .active(event.getActive())
                        .build();

                geofenceCache.put(geofence);

                log.info(
                    "Geofence cache updated: geofenceId={}, eventType={}",
                    event.getGeofenceId(),
                    event.getEventType()
                );
            }

            case GEOFENCE_DELETED -> {

                geofenceCache.remove(event.getGeofenceId());

                log.info(
                    "Geofence removed from cache: geofenceId={}",
                    event.getGeofenceId()
                );
            }
        }
    }
}