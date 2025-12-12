package com.ventry.Ventry.domain.user;

import com.ventry.Ventry.security.user.UserRole;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class User {

    @EqualsAndHashCode.Include
    private Long id;

    private String username;
    private String password;
    private String lastName;
    private String firstName;
    private String email;
    private UserRole role;

    public User(String username, String password,
                String lastName, String firstName,
                String email, UserRole role) {
        this.username = username;
        this.password = password;
        this.lastName = lastName;
        this.firstName = firstName;
        this.email = email;
        this.role = role;
    }

}
