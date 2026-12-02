package com.example.evaluacion.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger log = LoggerFactory.getLogger(RequestLoggingFilter.class);
    private static final Set<String> SENSITIVE_HEADERS = Set.of("authorization", "cookie", "set-cookie");

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String headers = Collections.list(request.getHeaderNames()).stream()
                .filter(name -> !SENSITIVE_HEADERS.contains(name.toLowerCase()))
                .map(name -> name + "=" + request.getHeader(name))
                .collect(Collectors.joining(", "));

        log.info("Incoming {} {} | headers=[{}]", request.getMethod(), request.getRequestURI(), headers);
        filterChain.doFilter(request, response);
    }
}