package com.smartwaste.tracking.geofence.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.geofence.GeofenceTransitionEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;

@Component
public class GeofenceTransitionEventProducer
        extends BaseKafkaProducer<GeofenceTransitionEvent> {

    private static final String TOPIC = "geofence-transition-events";

    public GeofenceTransitionEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate) {

        super(kafkaTemplate);
    }

    public void publish(GeofenceTransitionEvent event) {

        publish(
                TOPIC,
                event.getVehicleId().toString(),
                event
        );
    }
}