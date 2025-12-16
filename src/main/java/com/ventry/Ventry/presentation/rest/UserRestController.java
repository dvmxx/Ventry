package com.ventry.Ventry.presentation.rest;

import com.ventry.Ventry.application.dto.user.CreateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.application.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public class UserRestController {

    @RestController
    @RequestMapping("/api/auth")
    public class AuthRestController {

        @Autowired
        private UserService userService;

        @PostMapping("/register")
        public UserDTO registerUser(@Valid @RequestBody CreateUserDTO dto) {
            // Hier wird ein User immer mit ROLE_USER erstellt
            return userService.createUser(dto);
        }
    }
}
