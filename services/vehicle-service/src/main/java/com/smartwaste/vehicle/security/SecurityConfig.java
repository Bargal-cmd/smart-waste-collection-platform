package com.smartwaste.vehicle.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity

@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter() {

        JwtGrantedAuthoritiesConverter authoritiesConverter =
                new JwtGrantedAuthoritiesConverter();

        // WSO2 stores scopes in the "scope" claim
        authoritiesConverter.setAuthoritiesClaimName("scope");

        // Creates authorities like SCOPE_driver.read
        authoritiesConverter.setAuthorityPrefix("SCOPE_");

        JwtAuthenticationConverter jwtAuthenticationConverter =
                new JwtAuthenticationConverter();

        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

        return jwtAuthenticationConverter;
    }

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtDecoder jwtDecoder,
            JwtAuthenticationConverter jwtAuthenticationConverter) throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(auth -> auth

                        // Swagger
                        .requestMatchers(
                        		"/swagger-ui/**",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/swagger-ui.html",
                                "/actuator/health"
                        ).permitAll()
                        
                        .requestMatchers(HttpMethod.GET, "/api/v1/vehicles/**")
                        .hasAuthority("SCOPE_vehicle.read")

	                    .requestMatchers(HttpMethod.POST, "/api/v1/vehicles/**")
	                    .hasAuthority("SCOPE_vehicle.write")
	
	                    .requestMatchers(HttpMethod.PUT, "/api/v1/vehicles/**")
	                    .hasAuthority("SCOPE_vehicle.write")
	
	                    .requestMatchers(HttpMethod.DELETE, "/api/v1/vehicles/**")
	                    .hasAuthority("SCOPE_vehicle.write")
	                    .requestMatchers(HttpMethod.PATCH, "/api/v1/vehicles/**")
	                    .hasAuthority("SCOPE_vehicle.write")
                        // All other requests require authentication
	                    .requestMatchers(HttpMethod.GET, "/api/v1/vehicle-locations/**")
	                    .hasAuthority("SCOPE_vehicle.read")

	                    .requestMatchers(HttpMethod.POST, "/api/v1/vehicle-locations/**")
	                    .hasAuthority("SCOPE_vehicle.write")

	                    .requestMatchers(HttpMethod.PUT, "/api/v1/vehicle-locations/**")
	                    .hasAuthority("SCOPE_vehicle.write")

	                    .requestMatchers(HttpMethod.PATCH, "/api/v1/vehicle-locations/**")
	                    .hasAuthority("SCOPE_vehicle.write")

	                    .requestMatchers(HttpMethod.DELETE, "/api/v1/vehicle-locations/**")
	                    .hasAuthority("SCOPE_vehicle.write")
                        .anyRequest()
                        .authenticated()
                )

                .oauth2ResourceServer(oauth2 ->
                        oauth2.jwt(jwt -> jwt
                                .decoder(jwtDecoder)
                                .jwtAuthenticationConverter(jwtAuthenticationConverter)
                        )
                );

        return http.build();
    }
}