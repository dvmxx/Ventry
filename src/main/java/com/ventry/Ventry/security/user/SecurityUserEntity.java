package com.ventry.Ventry.security.user;

import com.ventry.Ventry.domain.user.UserRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "users") // singular "user" is a reserved keyword in postgres
@Entity
public class SecurityUserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String username;

    private String password;
    private String lastName;
    private String firstName;
    private String email;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    public SecurityUserEntity(String username, String password, String lastName, String firstName, String email,
                      UserRole role) {
        this.username = username;
        this.password = password;
        this.lastName = lastName;
        this.firstName = firstName;
        this.email = email;
        this.role = role;
    }
}
