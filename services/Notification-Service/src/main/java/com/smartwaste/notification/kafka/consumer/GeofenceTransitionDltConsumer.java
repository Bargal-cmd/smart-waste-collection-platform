package com.smartwaste.notification.kafka.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.geofence.GeofenceTransitionEvent;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class GeofenceTransitionDltConsumer {

    @KafkaListener(
            topics = KafkaTopics.GEOFENCE_TRANSITION_EVENTS_DLT,
            groupId = "notification-geofence-dlt",
            containerFactory = "geofenceTransitionDltKafkaListenerContainerFactory"
    )
    public void consume(GeofenceTransitionEvent event) {

        log.error(
                "GEOFENCE TRANSITION DLT EVENT: eventId={}, vehicleId={}, geofenceId={}, eventType={}, eventTime={}",
                event.getEventId(),
                event.getVehicleId(),
                event.getGeofenceId(),
                event.getEventType(),
                event.getEventTime()
        );
    }
}