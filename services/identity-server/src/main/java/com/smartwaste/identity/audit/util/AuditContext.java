package com.smartwaste.identity.audit.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

public final class AuditContext {

    private AuditContext() {
    }

    public static String getCurrentUsername() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (!(authentication instanceof JwtAuthenticationToken jwtAuthentication)) {
            return "SYSTEM";
        }

        Jwt jwt = jwtAuthentication.getToken();

        // 1. preferred_username (OIDC)
        String username = jwt.getClaimAsString("preferred_username");
        if (username != null && !username.isBlank()) {
            return username;
        }

        // 2. username (WSO2/custom)
        username = jwt.getClaimAsString("username");
        if (username != null && !username.isBlank()) {
            return username;
        }

        // 3. client_id (client_credentials)
        username = jwt.getClaimAsString("client_id");
        if (username != null && !username.isBlank()) {
            return username;
        }

        // 4. subject
        return jwt.getSubject();
    }
}