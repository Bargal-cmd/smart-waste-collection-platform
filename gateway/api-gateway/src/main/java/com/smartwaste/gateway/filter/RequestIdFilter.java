//package com.smartwaste.gateway.filter;
//
//import java.io.IOException;
//import java.util.UUID;
//
//import org.springframework.core.Ordered;
//import org.springframework.core.annotation.Order;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//@Component
//@Order(Ordered.HIGHEST_PRECEDENCE)
//public class RequestIdFilter extends OncePerRequestFilter {
//
//    public static final String REQUEST_ID = "X-Request-ID";
//    public static final String REQUEST_ID_ATTRIBUTE = "requestId";
//
//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain filterChain)
//            throws ServletException, IOException {
//
//        String requestId = request.getHeader(REQUEST_ID);
//
//        if (requestId == null || requestId.isBlank()) {
//            requestId = UUID.randomUUID().toString();
//        }
//
//        request.setAttribute(REQUEST_ID_ATTRIBUTE, requestId);
//
//        response.setHeader(REQUEST_ID, requestId);
//
//        filterChain.doFilter(request, response);
//    }
//}