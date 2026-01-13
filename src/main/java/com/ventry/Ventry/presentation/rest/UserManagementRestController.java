package com.ventry.Ventry.presentation.rest;


import com.ventry.Ventry.application.dto.user.CreateUserDTO;
import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.application.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users") //Base path for all endpoints
@PreAuthorize("hasRole('ADMINISTRATOR')") //only admins can access
public class UserManagementRestController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.findAllUsers();
    }

    @GetMapping("/{id}")
    public UserDTO getUser(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    //PutMapping for updating existing resources
    @PutMapping("/{id}")
    public UserDTO updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserDTO dto) {
        return userService.updateUser(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @PostMapping
    public UserDTO createUser(@Valid @RequestBody CreateUserDTO dto) {
        return userService.createUser(dto);
    }

}
