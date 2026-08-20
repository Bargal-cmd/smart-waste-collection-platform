package com.smartwaste.common.kafka.producer;

import lombok.RequiredArgsConstructor;

import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.kafka.core.KafkaTemplate;

@RequiredArgsConstructor
public abstract class BaseKafkaProducer<T> {

    private static final Logger log =
            LoggerFactory.getLogger(BaseKafkaProducer.class);

    private static final String CORRELATION_ID = "correlationId";

    private final KafkaTemplate<String, Object> kafkaTemplate;

    protected void publish(String topic, String key, T event) {

        String correlationId = MDC.get("requestId");

        ProducerRecord<String, Object> record =
                new ProducerRecord<>(topic, key, event);

        if (correlationId != null && !correlationId.isBlank()) {

            record.headers().add(
                    CORRELATION_ID,
                    correlationId.getBytes(java.nio.charset.StandardCharsets.UTF_8)
            );
        }

        kafkaTemplate.send(record);

        log.info(
                "Published event to topic={} key={} correlationId={} payload={}",
                topic,
                key,
                correlationId,
                event
        );
    }
}