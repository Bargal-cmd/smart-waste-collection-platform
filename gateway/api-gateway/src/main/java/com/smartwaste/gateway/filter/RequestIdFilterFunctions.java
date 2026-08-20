package com.smartwaste.gateway.filter;

import java.util.UUID;

import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

public final class RequestIdFilterFunctions {

    private RequestIdFilterFunctions() {
    }

    public static HandlerFilterFunction<ServerResponse, ServerResponse> requestId() {

        return (request, next) -> {

            String requestId = request.headers()
                    .firstHeader("X-Request-ID");

            if (requestId == null || requestId.isBlank()) {
                requestId = UUID.randomUUID().toString();
            }

            ServerRequest modifiedRequest =
                    ServerRequest.from(request)
                            .header("X-Request-ID", requestId)
                            .build();

            ServerResponse response =
                    next.handle(modifiedRequest);

            response.headers().set(
                    "X-Request-ID",
                    requestId
            );

            return response;
        };
    }
}