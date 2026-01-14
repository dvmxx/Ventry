package com.ventry.Ventry.domain.user;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    private User user;

    @BeforeEach
    void init() {
        // Given
        user = new User(
                "johndoe",
                "securePassword123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_USER
        );
    }

    @Test
    void createUser_WithConstructor() {
        // Then
        assertNotNull(user);
        assertEquals("johndoe", user.getUsername());
        assertEquals("securePassword123", user.getPassword());
        assertEquals("John", user.getFirstName());
        assertEquals("Doe", user.getLastName());
        assertEquals("john.doe@example.com", user.getEmail());
        assertEquals(UserRole.ROLE_USER, user.getRole());
        assertNull(user.getId()); // ID not set until persistence
    }

    @Test
    void createUser_WithDefaultConstructor() {
        // Given & When
        User emptyUser = new User();

        // Then
        assertNotNull(emptyUser);
        assertNull(emptyUser.getId());
        assertNull(emptyUser.getUsername());
        assertNull(emptyUser.getPassword());
        assertNull(emptyUser.getFirstName());
        assertNull(emptyUser.getLastName());
        assertNull(emptyUser.getEmail());
        assertNull(emptyUser.getRole());
    }

    @Test
    void setId_Success() {
        // When
        user.setId(100L);

        // Then
        assertEquals(100L, user.getId());
    }

    @Test
    void setUsername_Success() {
        // When
        user.setUsername("newusername");

        // Then
        assertEquals("newusername", user.getUsername());
    }

    @Test
    void setPassword_Success() {
        // When
        user.setPassword("newPassword456");

        // Then
        assertEquals("newPassword456", user.getPassword());
    }

    @Test
    void setFirstName_Success() {
        // When
        user.setFirstName("Jane");

        // Then
        assertEquals("Jane", user.getFirstName());
    }

    @Test
    void setLastName_Success() {
        // When
        user.setLastName("Smith");

        // Then
        assertEquals("Smith", user.getLastName());
    }

    @Test
    void setEmail_Success() {
        // When
        user.setEmail("jane.smith@example.com");

        // Then
        assertEquals("jane.smith@example.com", user.getEmail());
    }

    @Test
    void setRole_Success() {
        // When
        user.setRole(UserRole.ROLE_ADMINISTRATOR);

        // Then
        assertEquals(UserRole.ROLE_ADMINISTRATOR, user.getRole());
    }

    @Test
    void setRole_ToBackoffice() {
        // When
        user.setRole(UserRole.ROLE_BACKOFFICE);

        // Then
        assertEquals(UserRole.ROLE_BACKOFFICE, user.getRole());
    }

    @Test
    void setRole_ToFrontoffice() {
        // When
        user.setRole(UserRole.ROLE_FRONTOFFICE);

        // Then
        assertEquals(UserRole.ROLE_FRONTOFFICE, user.getRole());
    }

    @Test
    void createUser_WithAdministratorRole() {
        // Given & When
        User admin = new User(
                "admin",
                "adminPass",
                "User",
                "Admin",
                "admin@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );

        // Then
        assertNotNull(admin);
        assertEquals(UserRole.ROLE_ADMINISTRATOR, admin.getRole());
    }

    @Test
    void createUser_WithBackofficeRole() {
        // Given & When
        User backofficeUser = new User(
                "backoffice",
                "backofficePass",
                "Office",
                "Back",
                "backoffice@example.com",
                UserRole.ROLE_BACKOFFICE
        );

        // Then
        assertNotNull(backofficeUser);
        assertEquals(UserRole.ROLE_BACKOFFICE, backofficeUser.getRole());
    }

    @Test
    void createUser_WithFrontofficeRole() {
        // Given & When
        User frontofficeUser = new User(
                "frontoffice",
                "frontofficePass",
                "Office",
                "Front",
                "frontoffice@example.com",
                UserRole.ROLE_FRONTOFFICE
        );

        // Then
        assertNotNull(frontofficeUser);
        assertEquals(UserRole.ROLE_FRONTOFFICE, frontofficeUser.getRole());
    }

    @Test
    void equals_SameId_ReturnsTrue() {
        // Given
        user.setId(1L);
        User otherUser = new User(
                "differentUsername",
                "differentPassword",
                "User",
                "Different",
                "different@example.com",
                UserRole.ROLE_USER
        );
        otherUser.setId(1L);

        // When & Then
        assertEquals(user, otherUser);
    }

    @Test
    void equals_DifferentId_ReturnsFalse() {
        // Given
        user.setId(1L);
        User otherUser = new User(
                "johndoe",
                "securePassword123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_USER
        );
        otherUser.setId(2L);

        // When & Then
        assertNotEquals(user, otherUser);
    }

    @Test
    void hashCode_SameId_ReturnsSameHashCode() {
        // Given
        user.setId(1L);
        User otherUser = new User(
                "differentUsername",
                "differentPassword",
                "User",
                "Different",
                "different@example.com",
                UserRole.ROLE_USER
        );
        otherUser.setId(1L);

        // When & Then
        assertEquals(user.hashCode(), otherUser.hashCode());
    }
}