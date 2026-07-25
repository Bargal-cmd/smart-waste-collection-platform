
package com.smartwaste.vehicle.kafka.producer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;

@Service
public class VehicleLocationProducer extends BaseKafkaProducer<VehicleLocationEvent> {

    public VehicleLocationProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        super(kafkaTemplate);
    }

    public void publish(VehicleLocationEvent event) {

        String key = event.getVehicleId() != null
                ? event.getVehicleId().toString()
                : null;

        publish(
                KafkaTopics.VEHICLE_LOCATION,
                key,
                event);
    }
}