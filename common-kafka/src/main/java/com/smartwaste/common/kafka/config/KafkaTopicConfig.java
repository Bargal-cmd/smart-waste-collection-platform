package com.smartwaste.common.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import com.smartwaste.common.kafka.constants.KafkaTopics;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic driverEventsTopic() {
        return TopicBuilder.name(KafkaTopics.DRIVER_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic vehicleEventsTopic() {
        return TopicBuilder.name(KafkaTopics.VEHICLE_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic assignmentEventsTopic() {
        return TopicBuilder.name(KafkaTopics.ASSIGNMENT_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic vehicleLocationTopic() {
        return TopicBuilder.name(KafkaTopics.VEHICLE_LOCATION)
                .partitions(6)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic routeEventsTopic() {
        return TopicBuilder.name(KafkaTopics.ROUTE_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic notificationEventsTopic() {
        return TopicBuilder.name(KafkaTopics.NOTIFICATION_EVENTS)
                .partitions(3)
                .replicas(1)
                .build();
    }

}