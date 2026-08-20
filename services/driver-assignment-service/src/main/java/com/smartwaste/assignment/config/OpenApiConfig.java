package com.smartwaste.assignment.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
	@Bean
	public OpenAPI assignmentOpenAPI() {
	    return new OpenAPI()
	            .info(new Info()
	                    .title("Assignment Service API")
	                    .version("1.0.0")
	                    .description("Smart Waste Assignment Service APIs"))
	            .servers(List.of(
	                    new Server()
	                            .url("http://localhost:8080")
	                            .description("API Gateway")
	            ))
	            .components(
	                    new Components()
	                            .addSecuritySchemes(
	                                    "Bearer Authentication",
	                                    new SecurityScheme()
	                                            .type(SecurityScheme.Type.HTTP)
	                                            .scheme("bearer")
	                                            .bearerFormat("JWT")
	                            )
	            )
	            .addSecurityItem(
	                    new SecurityRequirement()
	                            .addList("Bearer Authentication")
	            );
	}
}