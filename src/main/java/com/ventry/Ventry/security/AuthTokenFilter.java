package com.ventry.Ventry.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ventry.Ventry.security.user.UserDetailsServiceImplementation;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
class AuthTokenFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    UserDetailsServiceImplementation userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            // Get the token
            String jwt = parseJwtFromCookie(request);

            // Check and validate token
            if (jwt != null && jwtUtils.validateJwtToken(jwt)) {

                // Get the username and details with the token
                final String username = jwtUtils.getUserFromJwtToken(jwt);
                final UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                // Create a new authentication token
                UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Set security context
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        } catch (Exception e) {
            System.out.println("Cannot set user authentication:" + e);
        }
        filterChain.doFilter(request, response);
    }

    // Function for parsing the JWT out of the request header
    private String parseJwt(HttpServletRequest request) {

        // Get the header for authorization
        String requestHeader = request.getHeader("Authorization");

        // Check the header for "Bearer "
        if (requestHeader != null && requestHeader.startsWith("Bearer ")) {
            // Return the token
            return requestHeader.substring(7); // "Bearer " has 7 characters
        }
        return null;
    }

    private String parseJwtFromCookie(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();

        final String JWT_COOKIE_NAME = "jwtToken";
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (JWT_COOKIE_NAME.equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }
}
