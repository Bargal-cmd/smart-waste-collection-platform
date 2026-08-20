package com.smartwaste.gateway.config;

import org.springframework.cloud.gateway.server.mvc.filter.SimpleFilterSupplier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.smartwaste.gateway.filter.RequestIdFilterFunctions;

@Configuration
public class RequestIdFilterConfiguration {

    @Bean
    public SimpleFilterSupplier requestIdFilterSupplier() {

        return new SimpleFilterSupplier(
                RequestIdFilterFunctions.class
        );
    }
}