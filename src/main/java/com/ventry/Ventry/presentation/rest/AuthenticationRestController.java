package com.ventry.Ventry.presentation.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ventry.Ventry.infrastructure.security.JwtUtils;

import io.jsonwebtoken.security.Password;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationRestController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUrils;

    @Autowired
    private Password PasswordEncoder;

    // Implement interfaces for all layers!!!
    // @Autowired
    // private UserJPARepository userRepository;
}
