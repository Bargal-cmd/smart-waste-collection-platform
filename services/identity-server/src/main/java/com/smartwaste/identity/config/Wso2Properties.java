package com.smartwaste.identity.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "wso2")
public class Wso2Properties {

    private String baseUrl;
    private String scimBaseUrl;

    private String clientId;
    private String clientSecret;

    private String adminUsername;
    private String adminPassword;
}