package com.ventry.Ventry.security;

import java.io.IOException;

import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
class AuthEntryPointJwt implements AuthenticationEntryPoint {

    // Function to handle unauthorized requests
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException authException) throws IOException, ServletException {
        // Only send error if response is not already committed
        if (!response.isCommitted()) {
            // response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "401 Unauthorized");
            response.sendRedirect("/login");
        }
    }
}
