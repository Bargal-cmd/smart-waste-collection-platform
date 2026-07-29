//package com.smartwaste.gateway.filter;
//
//import java.time.Duration;
//import java.time.Instant;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//
//import java.io.IOException;
//
//@Component
//public class LoggingFilter extends OncePerRequestFilter {
//
//    private static final Logger log =
//            LoggerFactory.getLogger(LoggingFilter.class);
//
//    @Override
//    protected void doFilterInternal(
//            HttpServletRequest request,
//            HttpServletResponse response,
//            FilterChain filterChain)
//            throws ServletException, IOException {
//
//        Instant start = Instant.now();
//
//        log.info("Incoming Request -> {} {}",
//                request.getMethod(),
//                request.getRequestURI());
//
//        try {
//
//            filterChain.doFilter(request, response);
//
//        } finally {
//
//            long time =
//                    Duration.between(start, Instant.now()).toMillis();
//
//            log.info(
//                    "Outgoing Response -> {} {} | Status={} | Time={} ms",
//                    request.getMethod(),
//                    request.getRequestURI(),
//                    response.getStatus(),
//                    time);
//        }
//    }
//}