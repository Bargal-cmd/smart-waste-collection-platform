package com.smartwaste.gateway.exception;

import java.io.IOException;
import java.time.LocalDateTime;

import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class GatewayAccessDeniedHandler implements AccessDeniedHandler {

    private static final String REQUEST_ID = "X-Request-ID";
    private static final String REQUEST_ID_ATTRIBUTE = "requestId";

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException)
            throws IOException {

        String requestId =
                (String) request.getAttribute(REQUEST_ID_ATTRIBUTE);

        String json = """
                {
                  "status": 403,
                  "error": "FORBIDDEN",
                  "message": "You do not have permission to access this resource",
                  "path": "%s",
                  "requestId": "%s",
                  "timestamp": "%s"
                }
                """.formatted(
                        request.getRequestURI(),
                        requestId,
                        LocalDateTime.now()
                );

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        response.setHeader(REQUEST_ID, requestId);

        response.getWriter().write(json);
    }
}