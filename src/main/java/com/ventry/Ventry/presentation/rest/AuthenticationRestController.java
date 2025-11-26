package com.ventry.Ventry.presentation.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ventry.Ventry.security.JwtUtils;
import com.ventry.Ventry.security.user.JPAUserRepository;
import com.ventry.Ventry.security.user.UserEntity;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationRestController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    JPAUserRepository userRepository;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public String registerUser(@RequestBody UserEntity user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            return "User already exists!";
        }

        final UserEntity newUser = new UserEntity(
                user.getUsername(),
                passwordEncoder.encode(user.getPassword()),
                user.getLastName(),
                user.getFirstName(),
                user.getEmail());
        userRepository.save(newUser);
        return "User was successfully registered!";
    }

    @PostMapping("/signin")
    public String authenticateUser(@RequestBody UserEntity user) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

        // Get username from the authentication principal not directly from the user
        final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        return jwtUtils.generateJwtToken(userDetails.getUsername());
    }

}
