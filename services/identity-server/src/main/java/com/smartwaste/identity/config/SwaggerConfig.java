package com.smartwaste.identity.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(

        info = @Info(

                title = "Smart Waste Identity Service API",

                version = "1.0.0",

                description = "Identity Service for Smart Waste Management Platform",

                contact = @Contact(

                        name = "Rahul Bargal"

                )
        )
)

@SecurityScheme(

        name = "Bearer Authentication",

        type = SecuritySchemeType.HTTP,

        scheme = "bearer",

        bearerFormat = "JWT"

)

public class SwaggerConfig {

}