package com.smartwaste.tracking.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.RouteDeviationEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;

@Component
public class RouteDeviationEventProducer
        extends BaseKafkaProducer<RouteDeviationEvent> {

    public RouteDeviationEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate) {

        super(kafkaTemplate);
    }

    public void publish(RouteDeviationEvent event) {

        publish(
                KafkaTopics.ROUTE_DEVIATION_EVENTS,
                event.getVehicleId().toString(),
                event
        );
    }
}