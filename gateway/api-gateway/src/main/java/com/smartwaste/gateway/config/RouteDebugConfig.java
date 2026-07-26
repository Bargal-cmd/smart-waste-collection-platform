package com.smartwaste.gateway.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

@Configuration
public class RouteDebugConfig {

    @Bean
    CommandLineRunner runner(Environment env) {
        return args -> {
            System.out.println("===== GATEWAY ROUTES =====");

            for (int i = 0; i < 10; i++) {
                System.out.println(
                    env.getProperty("spring.cloud.gateway.mvc.routes[" + i + "].id")
                );
                System.out.println(
                    env.getProperty("spring.cloud.gateway.mvc.routes[" + i + "].uri")
                );
                System.out.println(
                    env.getProperty("spring.cloud.gateway.mvc.routes[" + i + "].predicates[0]")
                );
            }
        };
    }
}