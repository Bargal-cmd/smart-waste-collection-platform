package com.smartwaste.vehicle.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.smartwaste.vehicle.event.VehicleLocationUpdatedEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
@Service
@RequiredArgsConstructor
@Slf4j
public class VehicleLocationProducer {

    private static final String TOPIC = "vehicle-location-updated";

    private final KafkaTemplate<String, VehicleLocationUpdatedEvent> kafkaTemplate;

    public void publishLocationUpdate(VehicleLocationUpdatedEvent event) {

        log.info("Publishing location update for Vehicle ID: {}", event.getVehicleId());

        kafkaTemplate.send(TOPIC, event.getVehicleId().toString(), event)
                .whenComplete((result, ex) -> {

                    if (ex == null) {
                        log.info(
                                "Location published successfully. Topic={}, Partition={}, Offset={}",
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().partition(),
                                result.getRecordMetadata().offset()
                        );
                    } else {
                        log.error(
                                "Failed to publish location update for Vehicle ID: {}",
                                event.getVehicleId(),
                                ex
                        );
                    }

                });
    }
}