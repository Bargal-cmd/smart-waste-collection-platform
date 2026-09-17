package com.smartwaste.notification.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;

import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;

import org.springframework.kafka.support.serializer.ErrorHandlingDeserializer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import org.springframework.util.backoff.FixedBackOff;

import com.smartwaste.common.kafka.constants.KafkaConsumerGroups;
import com.smartwaste.common.kafka.event.RouteDeviationEvent;
import com.smartwaste.common.kafka.geofence.GeofenceTransitionEvent;

@Configuration
public class KafkaConsumerConfig {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${spring.kafka.consumer.group-id}")
    private String groupId;


    // =========================================================
    // NORMAL KAFKA CONSUMER
    // =========================================================

    @Bean
    public ConsumerFactory<String, Object> consumerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );

        props.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                groupId
        );

        props.put(
                ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
                "earliest"
        );

        props.put(
                ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class
        );

        props.put(
                ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
                JsonDeserializer.class
        );

        props.put(
                JsonDeserializer.TRUSTED_PACKAGES,
                "com.smartwaste.common.kafka.event"
        );

        props.put(
                JsonDeserializer.VALUE_DEFAULT_TYPE,
                "com.smartwaste.common.kafka.event.VehicleLocationEvent"
        );

        props.put(
                JsonDeserializer.USE_TYPE_INFO_HEADERS,
                true
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }


    // =========================================================
    // COMMON ERROR HANDLER
    // 3 RETRIES + DLT
    // =========================================================

    @Bean
    public DefaultErrorHandler kafkaErrorHandler(
            KafkaTemplate<String, Object> kafkaTemplate) {

        DeadLetterPublishingRecoverer recoverer =
                new DeadLetterPublishingRecoverer(kafkaTemplate);

        FixedBackOff backOff =
                new FixedBackOff(2000L, 3L);

        return new DefaultErrorHandler(
                recoverer,
                backOff
        );
    }


    // =========================================================
    // NORMAL KAFKA LISTENER
    // =========================================================

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object>
            kafkaListenerContainerFactory(
                    ConsumerFactory<String, Object> consumerFactory,
                    DefaultErrorHandler kafkaErrorHandler) {

        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(
                consumerFactory
        );

        factory.setCommonErrorHandler(
                kafkaErrorHandler
        );

        return factory;
    }


    // =========================================================
    // GENERIC DLT LISTENER
    // =========================================================

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object>
            kafkaDltListenerContainerFactory(
                    ConsumerFactory<String, Object> consumerFactory) {

        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(
                consumerFactory
        );

        // No retry
        // No publishing back to DLT

        DefaultErrorHandler dltErrorHandler =
                new DefaultErrorHandler(
                        new FixedBackOff(0L, 0L)
                );

        factory.setCommonErrorHandler(
                dltErrorHandler
        );

        return factory;
    }


    // =========================================================
    // GEOFENCE TRANSITION CONSUMER
    // =========================================================

    @Bean
    public ConsumerFactory<String, GeofenceTransitionEvent>
            geofenceTransitionConsumerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );

        props.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                "notification-geofence"
        );

        props.put(
                ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
                "earliest"
        );

        props.put(
                ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class
        );

        // ErrorHandlingDeserializer handles
        // malformed/invalid JSON before listener invocation.

        props.put(
                ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
                ErrorHandlingDeserializer.class
        );

        // Actual JSON deserializer

        props.put(
                ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS,
                JsonDeserializer.class
        );

        props.put(
                JsonDeserializer.TRUSTED_PACKAGES,
                "com.smartwaste.common.kafka.geofence"
        );

        props.put(
                JsonDeserializer.VALUE_DEFAULT_TYPE,
                GeofenceTransitionEvent.class.getName()
        );

        props.put(
                JsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }


    // =========================================================
    // GEOFENCE TRANSITION LISTENER
    // =========================================================

    @Bean
    public ConcurrentKafkaListenerContainerFactory<
            String, GeofenceTransitionEvent>
            geofenceTransitionKafkaListenerContainerFactory(
                    ConsumerFactory<String, GeofenceTransitionEvent>
                            geofenceTransitionConsumerFactory,
                    DefaultErrorHandler kafkaErrorHandler) {

        ConcurrentKafkaListenerContainerFactory<
                String, GeofenceTransitionEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(
                geofenceTransitionConsumerFactory
        );

        factory.setCommonErrorHandler(
                kafkaErrorHandler
        );

        return factory;
    }
  @Bean
public ConsumerFactory<String, GeofenceTransitionEvent>
        geofenceTransitionDltConsumerFactory() {

    Map<String, Object> props = new HashMap<>();

    props.put(
        ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
        bootstrapServers
    );

    props.put(
        ConsumerConfig.GROUP_ID_CONFIG,
        "notification-geofence-dlt"
    );

    props.put(
        ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
        "earliest"
    );

    props.put(
        ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
        StringDeserializer.class
    );

    // IMPORTANT
    props.put(
        ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
        ErrorHandlingDeserializer.class
    );

    // Actual JSON deserializer
    props.put(
        ErrorHandlingDeserializer.VALUE_DESERIALIZER_CLASS,
        JsonDeserializer.class
    );

    props.put(
        JsonDeserializer.TRUSTED_PACKAGES,
        "com.smartwaste.common.kafka.geofence"
    );

    props.put(
        JsonDeserializer.VALUE_DEFAULT_TYPE,
        GeofenceTransitionEvent.class.getName()
    );

    props.put(
        JsonDeserializer.USE_TYPE_INFO_HEADERS,
        false
    );

    return new DefaultKafkaConsumerFactory<>(props);
}
    @Bean
    public ConcurrentKafkaListenerContainerFactory<
            String, GeofenceTransitionEvent>
            geofenceTransitionDltKafkaListenerContainerFactory(
                    ConsumerFactory<String, GeofenceTransitionEvent>
                            geofenceTransitionDltConsumerFactory) {

        ConcurrentKafkaListenerContainerFactory<
                String, GeofenceTransitionEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(
                geofenceTransitionDltConsumerFactory
        );

        // DLT message ko retry nahi karna
        DefaultErrorHandler dltErrorHandler =
                new DefaultErrorHandler(
                        new FixedBackOff(0L, 0L)
                );

        factory.setCommonErrorHandler(
                dltErrorHandler
        );

        return factory;
    }
    
    @Bean
    public ConsumerFactory<String, RouteDeviationEvent>
            routeDeviationEventConsumerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );

        props.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                KafkaConsumerGroups.NOTIFICATION_ROUTE_DEVIATION
        );

        props.put(
                ConsumerConfig.AUTO_OFFSET_RESET_CONFIG,
                "earliest"
        );

        props.put(
                ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,
                StringDeserializer.class
        );

        props.put(
                ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,
                JsonDeserializer.class
        );

        props.put(
                JsonDeserializer.TRUSTED_PACKAGES,
                "com.smartwaste.common.kafka.event"
        );

        props.put(
                JsonDeserializer.VALUE_DEFAULT_TYPE,
                RouteDeviationEvent.class.getName()
        );

        props.put(
                JsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, RouteDeviationEvent>
            routeDeviationKafkaListenerContainerFactory(
                    ConsumerFactory<String, RouteDeviationEvent>
                            routeDeviationEventConsumerFactory) {

        ConcurrentKafkaListenerContainerFactory<String, RouteDeviationEvent>
                factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(
                routeDeviationEventConsumerFactory
        );

        return factory;
    }
}