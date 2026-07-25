package com.smartwaste.vehicle.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;
@Configuration
@ConfigurationProperties(prefix = "app.messages")
@Getter
@Setter
public class MessageProperties {

    private String vehicleCreated;
    private String vehicleUpdated;
    private String vehicleDeleted;
    private String vehicleFound;
    private String vehicleList;
    private String vehicleNotFound;
    private String vehicleDuplicate;
}