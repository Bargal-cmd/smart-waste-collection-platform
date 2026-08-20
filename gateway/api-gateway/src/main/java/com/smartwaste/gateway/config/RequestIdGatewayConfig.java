package com.smartwaste.gateway.config;

import java.util.UUID;
import java.util.function.Function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.ServerRequest;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.setRequestHeader;

@Configuration
public class RequestIdGatewayConfig {

    @Bean
    public Function<ServerRequest, ServerRequest> requestIdBeforeFilter() {

        return request -> {

            String requestId = request.headers()
                    .firstHeader("X-Request-ID");

            if (requestId == null || requestId.isBlank()) {
                requestId = UUID.randomUUID().toString();
            }

            return setRequestHeader(
                    "X-Request-ID",
                    requestId
            ).apply(request);
        };
    }
}