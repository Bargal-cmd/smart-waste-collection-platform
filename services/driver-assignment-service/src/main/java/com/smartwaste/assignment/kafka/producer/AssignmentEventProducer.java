package com.smartwaste.assignment.kafka.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.smartwaste.common.kafka.constants.KafkaTopics;
import com.smartwaste.common.kafka.event.AssignmentEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class AssignmentEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishAssignmentEvent(AssignmentEvent event) {

        kafkaTemplate.send(
                KafkaTopics.ASSIGNMENT_EVENTS,
                event.getAssignmentId().toString(),
                event);

        log.info(
                "Published Assignment Event [{}] for Assignment ID: {}",
                event.getEventType(),
                event.getAssignmentId());
    }

}