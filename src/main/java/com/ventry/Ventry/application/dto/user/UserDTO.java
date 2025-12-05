package com.ventry.Ventry.application.dto.user;

import com.ventry.Ventry.security.user.UserRole;

public record UserDTO(
        Long id,
        String username,
        String firstName,
        String lastName,
        String email,
        UserRole role
) {
    public String fullName() {
        return firstName + " " + lastName;
    }
}
