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
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional // Rollback after each test
public class UserRepositoryImplementationTest {

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    private String testUsername;
    private String testEmail;

    @BeforeEach
    void init() {
        // Given
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        this.testUsername = "testuser_" + uniqueId; //unique because duplicates
        this.testEmail = "test." + uniqueId + "@example.com";
        testUser = new User(
                testUsername,
                "password123",
                "User",
                "Test",
                testEmail, //unique because duplicates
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
        assertEquals(testUsername, savedUser.getUsername());
        assertEquals("password123", savedUser.getPassword());
        assertEquals("Test", savedUser.getFirstName());
        assertEquals("User", savedUser.getLastName());
        assertEquals(testEmail, savedUser.getEmail());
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
        assertEquals(testUser.getUsername(), foundUser.get().getUsername());
        assertEquals(testUser.getFirstName(), foundUser.get().getFirstName());
        assertEquals(testUser.getLastName(), foundUser.get().getLastName());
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
        User savedUser = userRepository.save(testUser);

        // When
        Optional<User> foundUser = userRepository.findByUsername(savedUser.getUsername());

        // Then
        assertTrue(foundUser.isPresent());
        assertEquals(savedUser.getUsername(), foundUser.get().getUsername());
        assertEquals(savedUser.getEmail(), foundUser.get().getEmail());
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

        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        User user2 = new User(
                "anotheruser" + uniqueId,
                "password456",
                "User",
                "Another",
                "another.user." + uniqueId + "@example.com",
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
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        User adminUser = new User(
                "admin" + uniqueId,
                "adminPassword",
                "User",
                "Admin",
                "admin." + uniqueId + "@example.com",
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
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        User backofficeUser = new User(
                "backoffice" + uniqueId,
                "backofficePassword",
                "User",
                "Backoffice",
                "backoffice." + uniqueId + "@example.com",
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
        String uniqueId = UUID.randomUUID().toString().substring(0, 8);
        User frontofficeUser = new User(
                "frontoffice" + uniqueId,
                "frontofficePassword",
                "User",
                "Frontoffice",
                "frontoffice." + uniqueId + "@example.com",
                UserRole.ROLE_FRONTOFFICE
        );

        // When
        User savedUser = userRepository.save(frontofficeUser);

        // Then
        assertNotNull(savedUser.getId());
        assertEquals(UserRole.ROLE_FRONTOFFICE, savedUser.getRole());
    }
}