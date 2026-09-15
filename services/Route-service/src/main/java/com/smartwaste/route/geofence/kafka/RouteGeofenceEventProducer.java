package com.smartwaste.route.geofence.kafka;


import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.geofence.RouteGeofenceEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class RouteGeofenceEventProducer
        extends BaseKafkaProducer<RouteGeofenceEvent> {

    public RouteGeofenceEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate) {
        super(kafkaTemplate);
    }

    public void publish(RouteGeofenceEvent event) {

        publish(
                KafkaTopics.ROUTE_GEOFENCE_EVENTS,
                event.getRouteId().toString(),
                event
        );
    }
}