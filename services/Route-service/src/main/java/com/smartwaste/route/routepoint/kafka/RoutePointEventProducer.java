package com.smartwaste.route.routepoint.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RoutePointEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;


@Component
public class RoutePointEventProducer
        extends BaseKafkaProducer<RoutePointEvent> {

    public RoutePointEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate) {

        super(kafkaTemplate);
    }

    public void publish(RoutePointEvent event) {

        publish(
                KafkaTopics.ROUTE_POINT_EVENTS,
                event.getRouteId().toString(),
                event
        );
    }
}