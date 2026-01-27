package com.ventry.Ventry.presentation.rest;

import com.ventry.Ventry.infrastructure.entity.UserEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
import com.ventry.Ventry.security.user.LoginRequest;
import com.ventry.Ventry.domain.repository.UserRepository;
import com.ventry.Ventry.domain.user.User;
import com.ventry.Ventry.domain.user.UserRole;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationRestController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    UserRepository userRepository;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/createUser")
    public String registerUser(@RequestBody UserEntity user) {
        if (!userRepository.findByUsername(user.getUsername()).isEmpty()) {
            return "User already exists!";
        }

        final User newUser = new User(
                user.getUsername(),
                passwordEncoder.encode(user.getPassword()),
                user.getLastName(),
                user.getFirstName(),
                user.getEmail(),
                UserRole.ROLE_USER);
        userRepository.save(newUser);
        return "User was successfully registered!";
    }

    @PostMapping("/login")
    public ResponseEntity<String> authenticateUser(@RequestBody LoginRequest loginRequest,
            HttpServletResponse loginResponse) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),
                        loginRequest.getPassword()));

        // Get username from the authentication principal not directly from the user
        final UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtUtils.generateJwtToken(userDetails.getUsername());

        // Set JWT as a cookie (HTTP Only?)
        Cookie cookie = new Cookie("jwtToken", jwt);
        // Set the cookie for the whole application
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        // Set expiration (Divide by 1000 because this method uses seconds)
        cookie.setMaxAge(jwtUtils.getJwtExpirationMs() / 1000);
        // This flag is only needed for HTTPS/TLS connections
        // cookie.setSecure(true);
        loginResponse.addCookie(cookie);
        return ResponseEntity.ok("Login was successful!");
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletResponse response) {
        // Invalidation of JWT cookie by setting maxAge to 0
        Cookie cookie = new Cookie("jwtToken", null);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setMaxAge(0); // expire cookie
        response.addCookie(cookie);

        return ResponseEntity.ok("Logout was successful!");
    }
}
