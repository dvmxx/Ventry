package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.repository.UserRepository;
import com.ventry.Ventry.domain.user.User;
import com.ventry.Ventry.domain.user.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional // Rollback after each test
public class UserRepositoryImplementationTest {

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @BeforeEach
    void init() {
        // Given
        testUser = new User(
                "testuser",
                "password123",
                "Test",
                "User",
                "test.user@example.com",
                UserRole.ROLE_USER
        );
    }

    @Test
    void save_Success() {
        // Given in @BeforeEach

        // When
        User savedUser = userRepository.save(testUser);

        // Then
        assertNotNull(savedUser);
        assertNotNull(savedUser.getId());
        assertEquals("testuser", savedUser.getUsername());
        assertEquals("password123", savedUser.getPassword());
        assertEquals("Test", savedUser.getFirstName());
        assertEquals("User", savedUser.getLastName());
        assertEquals("test.user@example.com", savedUser.getEmail());
        assertEquals(UserRole.ROLE_USER, savedUser.getRole());
    }

    @Test
    void findById_Success() {
        // Given
        User savedUser = userRepository.save(testUser);
        Long userId = savedUser.getId();

        // When
        Optional<User> foundUser = userRepository.findById(userId);

        // Then
        assertTrue(foundUser.isPresent());
        assertEquals(userId, foundUser.get().getId());
        assertEquals("testuser", foundUser.get().getUsername());
        assertEquals("Test", foundUser.get().getFirstName());
        assertEquals("User", foundUser.get().getLastName());
    }

    @Test
    void findById_NotFound() {
        // Given
        Long nonExistentId = 999999L;

        // When
        Optional<User> result = userRepository.findById(nonExistentId);

        // Then
        assertFalse(result.isPresent());
    }

    @Test
    void findByUsername_Success() {
        // Given
        userRepository.save(testUser);

        // When
        Optional<User> foundUser = userRepository.findByUsername("testuser");

        // Then
        assertTrue(foundUser.isPresent());
        assertEquals("testuser", foundUser.get().getUsername());
        assertEquals("test.user@example.com", foundUser.get().getEmail());
    }

    @Test
    void findByUsername_NotFound() {
        // Given
        String nonExistentUsername = "nonexistentuser";

        // When
        Optional<User> result = userRepository.findByUsername(nonExistentUsername);

        // Then
        assertFalse(result.isPresent());
    }

    @Test
    void findAll_Success() {
        // Given
        userRepository.save(testUser);

        User user2 = new User(
                "anotheruser",
                "password456",
                "Another",
                "User",
                "another.user@example.com",
                UserRole.ROLE_BACKOFFICE
        );
        userRepository.save(user2);

        // When
        List<User> users = userRepository.findAll();

        // Then
        assertNotNull(users);
        assertTrue(users.size() >= 2); // At least the 2 test users
    }

    @Test
    void existsById_True() {
        // Given
        User savedUser = userRepository.save(testUser);
        Long userId = savedUser.getId();

        // When
        boolean exists = userRepository.existsById(userId);

        // Then
        assertTrue(exists);
    }

    @Test
    void existsById_False() {
        // Given
        Long nonExistentId = 999999L;

        // When
        boolean exists = userRepository.existsById(nonExistentId);

        // Then
        assertFalse(exists);
    }

    @Test
    void deleteById_Success() {
        // Given
        User savedUser = userRepository.save(testUser);
        Long userId = savedUser.getId();

        // When
        userRepository.deleteById(userId);

        // Then
        boolean exists = userRepository.existsById(userId);
        assertFalse(exists);
    }

    @Test
    void save_Update_Success() {
        // Given
        User savedUser = userRepository.save(testUser);
        Long userId = savedUser.getId();

        // When
        savedUser.setFirstName("Updated");
        savedUser.setLastName("Name");
        savedUser.setEmail("updated.email@example.com");
        savedUser.setRole(UserRole.ROLE_ADMINISTRATOR);
        User updatedUser = userRepository.save(savedUser);

        // Then
        assertEquals(userId, updatedUser.getId());
        assertEquals("Updated", updatedUser.getFirstName());
        assertEquals("Name", updatedUser.getLastName());
        assertEquals("updated.email@example.com", updatedUser.getEmail());
        assertEquals(UserRole.ROLE_ADMINISTRATOR, updatedUser.getRole());
    }

    @Test
    void save_WithAdministratorRole_Success() {
        // Given
        User adminUser = new User(
                "admin",
                "adminPassword",
                "Admin",
                "User",
                "admin@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );

        // When
        User savedUser = userRepository.save(adminUser);

        // Then
        assertNotNull(savedUser.getId());
        assertEquals(UserRole.ROLE_ADMINISTRATOR, savedUser.getRole());
    }

    @Test
    void save_WithBackofficeRole_Success() {
        // Given
        User backofficeUser = new User(
                "backoffice",
                "backofficePassword",
                "Backoffice",
                "User",
                "backoffice@example.com",
                UserRole.ROLE_BACKOFFICE
        );

        // When
        User savedUser = userRepository.save(backofficeUser);

        // Then
        assertNotNull(savedUser.getId());
        assertEquals(UserRole.ROLE_BACKOFFICE, savedUser.getRole());
    }

    @Test
    void save_WithFrontofficeRole_Success() {
        // Given
        User frontofficeUser = new User(
                "frontoffice",
                "frontofficePassword",
                "Frontoffice",
                "User",
                "frontoffice@example.com",
                UserRole.ROLE_FRONTOFFICE
        );

        // When
        User savedUser = userRepository.save(frontofficeUser);

        // Then
        assertNotNull(savedUser.getId());
        assertEquals(UserRole.ROLE_FRONTOFFICE, savedUser.getRole());
    }
}