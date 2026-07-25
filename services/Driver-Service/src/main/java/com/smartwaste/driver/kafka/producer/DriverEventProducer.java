package com.smartwaste.driver.kafka.producer;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.DriverEvent;
import com.smartwaste.common.kafka.producer.BaseKafkaProducer;

@Service
public class DriverEventProducer extends BaseKafkaProducer<DriverEvent> {

    public DriverEventProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        super(kafkaTemplate);
    }

    public void publish(DriverEvent event) {
        publish(
                KafkaTopics.DRIVER_EVENTS,
                event.getDriverId().toString(),
                event
        );
    }
}