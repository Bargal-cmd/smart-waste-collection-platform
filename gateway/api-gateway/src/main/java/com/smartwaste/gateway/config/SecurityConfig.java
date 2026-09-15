package com.smartwaste.gateway.config;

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

import com.smartwaste.gateway.exception.GatewayAccessDeniedHandler;
import com.smartwaste.gateway.exception.GatewayAuthenticationEntryPoint;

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

        jwtAuthenticationConverter.setJwtGrantedAuthoritiesConverter(
                authoritiesConverter
        );

        return jwtAuthenticationConverter;
    }

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtDecoder jwtDecoder,
            JwtAuthenticationConverter jwtAuthenticationConverter,
            GatewayAuthenticationEntryPoint authenticationEntryPoint,
            GatewayAccessDeniedHandler accessDeniedHandler)
            throws Exception {

        http
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(auth -> auth

                        // ================= Public Swagger =================

                        .requestMatchers(
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/v3/api-docs",
                                "/v3/api-docs/**",

                                "/driver/v3/api-docs",
                                "/vehicle/v3/api-docs",
                                "/assignment/v3/api-docs",
                                "/notification/v3/api-docs",
                                "/route/v3/api-docs",
                                "/tracking/v3/api-docs"
                        ).permitAll()

                        // ================= Driver API =================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/drivers/**"
                        ).hasAuthority("SCOPE_driver.read")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/drivers/**"
                        ).hasAuthority("SCOPE_driver.write")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/drivers/**"
                        ).hasAuthority("SCOPE_driver.write")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/v1/drivers/**"
                        ).hasAuthority("SCOPE_driver.write")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/drivers/**"
                        ).hasAuthority("SCOPE_driver.write")


                        // ================= Vehicle API =================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/vehicles/**"
                        ).hasAuthority("SCOPE_vehicle.read")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/vehicles/**"
                        ).hasAuthority("SCOPE_vehicle.write")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/vehicles/**"
                        ).hasAuthority("SCOPE_vehicle.write")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/v1/vehicles/**"
                        ).hasAuthority("SCOPE_vehicle.write")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/vehicles/**"
                        ).hasAuthority("SCOPE_vehicle.write")


                        // ================= Route API =================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/routes/**"
                        ).hasAuthority("SCOPE_route.read")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/routes/**"
                        ).hasAuthority("SCOPE_route.write")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/routes/**"
                        ).hasAuthority("SCOPE_route.write")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/v1/routes/**"
                        ).hasAuthority("SCOPE_route.write")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/routes/**"
                        ).hasAuthority("SCOPE_route.write")


                        // ================= Tracking API =================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/tracking/**"
                        ).hasAuthority("SCOPE_tracking.read")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/tracking/**"
                        ).hasAuthority("SCOPE_tracking.write")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/tracking/**"
                        ).hasAuthority("SCOPE_tracking.write")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/v1/tracking/**"
                        ).hasAuthority("SCOPE_tracking.write")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/tracking/**"
                        ).hasAuthority("SCOPE_tracking.write")


                        // ================= Assignment API =================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/assignments/**"
                        ).hasAuthority("SCOPE_assignment.read")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/assignments/**"
                        ).hasAuthority("SCOPE_assignment.write")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/assignments/**"
                        ).hasAuthority("SCOPE_assignment.write")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/v1/assignments/**"
                        ).hasAuthority("SCOPE_assignment.write")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/assignments/**"
                        ).hasAuthority("SCOPE_assignment.write")


                        // ================= Notification API =================

                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/v1/notifications/**"
                        ).hasAuthority("SCOPE_notification.read")

                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/v1/notifications/**"
                        ).hasAuthority("SCOPE_notification.write")

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/v1/notifications/**"
                        ).hasAuthority("SCOPE_notification.write")

                        .requestMatchers(
                                HttpMethod.PATCH,
                                "/api/v1/notifications/**"
                        ).hasAuthority("SCOPE_notification.write")

                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/v1/notifications/**"
                        ).hasAuthority("SCOPE_notification.write")

                     // Corporation API

                        .requestMatchers(HttpMethod.GET, "/api/v1/corporations/**")
                        .hasAuthority("SCOPE_route.read")

                        .requestMatchers(HttpMethod.POST, "/api/v1/corporations/**")
                        .hasAuthority("SCOPE_route.write")

                        .requestMatchers(HttpMethod.PUT, "/api/v1/corporations/**")
                        .hasAuthority("SCOPE_route.write")

                        .requestMatchers(HttpMethod.DELETE, "/api/v1/corporations/**")
                        .hasAuthority("SCOPE_route.write")

                        // Area API

                        .requestMatchers(HttpMethod.GET, "/api/v1/areas/**")
                        .hasAuthority("SCOPE_route.read")

                        .requestMatchers(HttpMethod.POST, "/api/v1/areas/**")
                        .hasAuthority("SCOPE_route.write")

                        .requestMatchers(HttpMethod.PUT, "/api/v1/areas/**")
                        .hasAuthority("SCOPE_route.write")

                        .requestMatchers(HttpMethod.DELETE, "/api/v1/areas/**")
                        .hasAuthority("SCOPE_route.write")

                      
                        // ================= Any Other Request =================
                        .anyRequest().authenticated()
                		)

                		.exceptionHandling(exception -> exception
                		        .authenticationEntryPoint(authenticationEntryPoint)
                		        .accessDeniedHandler(accessDeniedHandler)
                		)

                		.oauth2ResourceServer(oauth2 ->
                		        oauth2
                		                .authenticationEntryPoint(authenticationEntryPoint)
                		                .accessDeniedHandler(accessDeniedHandler)
                		                .jwt(jwt -> jwt
                		                        .decoder(jwtDecoder)
                		                        .jwtAuthenticationConverter(
                		                                jwtAuthenticationConverter
                		                        )
                		                )
                		);

        return http.build();
    }
}