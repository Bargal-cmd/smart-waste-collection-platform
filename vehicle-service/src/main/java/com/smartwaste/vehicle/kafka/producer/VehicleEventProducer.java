package com.smartwaste.vehicle.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;

@Service
public class VehicleEventProducer extends BaseKafkaProducer<VehicleEvent> {

    public VehicleEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        super(kafkaTemplate);
    }

    public void publish(VehicleEvent event) {
        publish(
                KafkaTopics.VEHICLE_EVENTS,
                event.getVehicleId().toString(),
                event);
    }
}