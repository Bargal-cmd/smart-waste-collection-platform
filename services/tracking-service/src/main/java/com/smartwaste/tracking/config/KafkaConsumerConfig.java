package com.smartwaste.tracking.config;

import java.util.HashMap;
import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import com.smartwaste.common.kafka.event.RouteEvent;
import com.smartwaste.common.kafka.event.RoutePointEvent;
import com.smartwaste.common.kafka.event.VehicleLocationEvent;
import com.smartwaste.common.kafka.geofence.RouteGeofenceEvent;

@Configuration
@EnableKafka
public class KafkaConsumerConfig {

    @Value("${spring.kafka.bootstrap-servers}")
    private String bootstrapServers;

    @Value("${spring.kafka.consumer.group-id}")
    private String groupId;

    // =========================================================
    // Geofence Consumer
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
                "com.smartwaste.common.kafka.geofence"
        );

        props.put(
                JsonDeserializer.VALUE_DEFAULT_TYPE,
                "com.smartwaste.common.kafka.geofence.GeofenceEvent"
        );

        props.put(
                JsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, Object>
            kafkaListenerContainerFactory(
                    ConsumerFactory<String, Object> consumerFactory) {

        ConcurrentKafkaListenerContainerFactory<String, Object> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(consumerFactory);

        return factory;
    }

    // =========================================================
    // Route Consumer
    // =========================================================

    @Bean
    public ConsumerFactory<String, RouteEvent>
            routeEventConsumerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );

        props.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                "tracking-route"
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
                RouteEvent.class.getName()
        );

        props.put(
                JsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, RouteEvent>
            routeEventKafkaListenerContainerFactory(
                    ConsumerFactory<String, RouteEvent>
                            routeEventConsumerFactory) {

        ConcurrentKafkaListenerContainerFactory<String, RouteEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();

        factory.setConsumerFactory(routeEventConsumerFactory);

        return factory;
    }
    @Bean
    public ConsumerFactory<String, VehicleLocationEvent>
            vehicleLocationConsumerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(
            ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
            bootstrapServers
        );

        props.put(
            ConsumerConfig.GROUP_ID_CONFIG,
            "tracking-location"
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
            VehicleLocationEvent.class.getName()
        );

        props.put(
            JsonDeserializer.USE_TYPE_INFO_HEADERS,
            false
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, VehicleLocationEvent>
            vehicleLocationKafkaListenerContainerFactory(
                    ConsumerFactory<String, VehicleLocationEvent>
                            vehicleLocationConsumerFactory) {

        var factory =
                new ConcurrentKafkaListenerContainerFactory<
                        String, VehicleLocationEvent>();

        factory.setConsumerFactory(vehicleLocationConsumerFactory);

        return factory;
    }
    @Bean
    public ConsumerFactory<String, RouteGeofenceEvent>
    routeGeofenceEventConsumerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );

        props.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                "tracking-route-geofence"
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
                RouteGeofenceEvent.class.getName()
        );

        props.put(
                JsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, RouteGeofenceEvent>
    routeGeofenceEventKafkaListenerContainerFactory(
            ConsumerFactory<String, RouteGeofenceEvent>
                    routeGeofenceEventConsumerFactory) {

        var factory =
                new ConcurrentKafkaListenerContainerFactory<
                        String, RouteGeofenceEvent>();

        factory.setConsumerFactory(
                routeGeofenceEventConsumerFactory
        );

        return factory;
    }
    
    @Bean
    public ConsumerFactory<String, RoutePointEvent>
            routePointEventConsumerFactory() {

        Map<String, Object> props = new HashMap<>();

        props.put(
                ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG,
                bootstrapServers
        );

        props.put(
                ConsumerConfig.GROUP_ID_CONFIG,
                "tracking-route-point"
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
                RoutePointEvent.class.getName()
        );

        props.put(
                JsonDeserializer.USE_TYPE_INFO_HEADERS,
                false
        );

        return new DefaultKafkaConsumerFactory<>(props);
    }
    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, RoutePointEvent>
            routePointEventKafkaListenerContainerFactory(
                    ConsumerFactory<String, RoutePointEvent>
                            routePointEventConsumerFactory) {

        var factory =
                new ConcurrentKafkaListenerContainerFactory<
                        String, RoutePointEvent>();

        factory.setConsumerFactory(
                routePointEventConsumerFactory
        );

        return factory;
    }
    
}