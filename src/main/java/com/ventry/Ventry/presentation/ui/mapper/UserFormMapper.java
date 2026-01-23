package com.ventry.Ventry.presentation.ui.mapper;

import com.ventry.Ventry.application.dto.user.CreateUserDTO;
import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.presentation.ui.form.UserForm;
import org.springframework.stereotype.Component;

@Component
public class UserFormMapper {

    public CreateUserDTO toCreateDto(UserForm form) {
        return new CreateUserDTO(
                form.getUsername(),
                form.getPassword(),
                form.getFirstName(),
                form.getLastName(),
                form.getEmail()
        );
    }
}