package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.user.CreateUserDTO;
import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import jakarta.validation.Valid;

import java.util.List;

public interface UserService {

    //List all users
    List<UserDTO> findAllUsers();

    UserDTO findUserById(Long id);

    //Update User incl. role assignment
    UserDTO updateUser(Long id, UpdateUserDTO dto);

    void deleteUser(Long id);

    UserDTO createUser(@Valid CreateUserDTO dto);
}
