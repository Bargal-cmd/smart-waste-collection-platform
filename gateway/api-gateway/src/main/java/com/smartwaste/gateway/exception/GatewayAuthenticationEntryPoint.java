package com.smartwaste.gateway.exception;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class GatewayAuthenticationEntryPoint
        implements AuthenticationEntryPoint {

    private static final String REQUEST_ID_ATTRIBUTE = "requestId";

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException)
            throws IOException {

        String requestId =
                (String) request.getAttribute(REQUEST_ID_ATTRIBUTE);

        String json = """
                {
                  "status": 401,
                  "error": "UNAUTHORIZED",
                  "message": "Authentication is required",
                  "path": "%s",
                  "requestId": "%s",
                  "timestamp": "%s"
                }
                """.formatted(
                        request.getRequestURI(),
                        requestId,
                        LocalDateTime.now()
                );

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setHeader("X-Request-ID", requestId);

        response.getWriter().write(json);
    }
}