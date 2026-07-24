package com.smartwaste.common.kafka.producer;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.kafka.core.KafkaTemplate;

@Slf4j
@RequiredArgsConstructor
public abstract class BaseKafkaProducer<T> {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    protected void publish(String topic, String key, T event) {

        kafkaTemplate.send(topic, key, event);

        log.info("Published event to topic={} key={} payload={}",
                topic,
                key,
                event);
    }
}