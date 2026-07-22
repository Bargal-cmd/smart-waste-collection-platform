package com.smartwaste.vehicle.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app.messages")
public class MessageProperties {

    private String vehicleCreated;
    private String vehicleUpdated;
    private String vehicleDeleted;
    private String vehicleFound;
    private String vehicleList;
    private String vehicleNotFound;
    private String vehicleDuplicate;
}