package com.ventry.Ventry.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
@EnableMethodSecurity
class SecurityConfiguration {

    @Autowired
    private AuthEntryPointJwt authEntryPointJwt;

    @Autowired
    private AuthTokenFilter authTokenFilter;

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfiguration) throws Exception {
        return authConfiguration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // Most commonly used password encoder in spring
    }

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        // This completely ignores the following paths in the filter chain.
        return (web) -> web.ignoring().requestMatchers(
                "/css/**",
                "/js/**",
                "/uploads/**",
                "*.png",
                "*.webp",
                "*.jpg",
                "*.jpeg",
                "*.svg",
                "*.ico",
                "*.mp4",
                "/*.png",
                "/*.svg",
                "/*.ico");
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .cors(AbstractHttpConfigurer::disable)
                .formLogin(formLogin ->
                        formLogin
                                .loginPage("/login").permitAll()
                )
                // Set the authentication entry point
                .exceptionHandling(e -> e.authenticationEntryPoint(authEntryPointJwt))
                // Set the session to statless (as JWTs are used)
                .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Set public endpoints and require authentication for all others
                .authorizeHttpRequests(authorize -> authorize
                        // Endpoints that dont need authentication
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/").permitAll()
                        .requestMatchers("/login").permitAll()
                        .requestMatchers("/error").permitAll() // Allow error page
                        .requestMatchers("/events").permitAll() // Allow event list page
                        .requestMatchers("/events/**").permitAll() // Allow event detail pages
                        .requestMatchers("/api/hiking-route/**").permitAll() //Allow hiking route API
                        .requestMatchers("/swagger-ui/**").permitAll() // Swagger can be accessed freely
                        .requestMatchers("v3/api-docs/**").permitAll() // Needed for swagger
                        .requestMatchers("/api/users/**").hasRole("ADMINISTRATOR") // Admin-only API
                        .requestMatchers("/users/**").hasRole("ADMINISTRATOR") //Admin-only UI
                        // All other request need authentication
                        .anyRequest().authenticated()
                );

        httpSecurity.addFilterBefore(authTokenFilter, BasicAuthenticationFilter.class);
        return httpSecurity.build();
    }
}
