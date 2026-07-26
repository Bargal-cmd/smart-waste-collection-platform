package com.smartwaste.tracking.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class VehicleLocationEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishLocationEvent(VehicleLocationEvent event) {

        kafkaTemplate.send(
                KafkaTopics.VEHICLE_LOCATION,
                event.getVehicleId().toString(),
                event);

        log.info("Published VehicleLocationEvent : {}", event);
    }
}