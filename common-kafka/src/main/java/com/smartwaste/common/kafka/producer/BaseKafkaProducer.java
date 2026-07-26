package com.smartwaste.common.kafka.producer;

import lombok.RequiredArgsConstructor;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;



@RequiredArgsConstructor
public abstract class BaseKafkaProducer<T> {
	 private static final Logger log =
	            LoggerFactory.getLogger(BaseKafkaProducer.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;

    protected void publish(String topic, String key, T event) {

        kafkaTemplate.send(topic, key, event);

        log.info("Published event to topic={} key={} payload={}",
                topic,
                key,
                event);
    }
}