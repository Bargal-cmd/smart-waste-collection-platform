package com.smartwaste.route.geofence.kafka;

import com.smartwaste.common.kafka.geofence.GeofenceEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class GeofenceEventProducer extends BaseKafkaProducer<GeofenceEvent> {

    private static final String TOPIC = "geofence-events";

    public GeofenceEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate) {
        super(kafkaTemplate);
    }

    public void publish(GeofenceEvent event) {

        publish(
                TOPIC,
                event.getGeofenceId().toString(),
                event
        );
    }
}