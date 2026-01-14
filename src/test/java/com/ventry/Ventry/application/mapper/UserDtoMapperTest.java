package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.domain.user.User;
import com.ventry.Ventry.domain.user.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserDtoMapperTest {

    @Autowired
    private UserDtoMapper userDtoMapper;

    private User testUser;

    @BeforeEach
    void init() {
        // Given
        testUser = new User(
                "johndoe",
                "password123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_USER
        );
        testUser.setId(100L);
    }

    @Test
    void toDto_Success() {
        // When
        UserDTO result = userDtoMapper.toDto(testUser);

        // Then
        assertNotNull(result);
        assertEquals(100L, result.id());
        assertEquals("johndoe", result.username());
        assertEquals("John", result.firstName());
        assertEquals("Doe", result.lastName());
        assertEquals("john.doe@example.com", result.email());
        assertEquals(UserRole.ROLE_USER, result.role());
    }

    @Test
    void toDto_WithNullId() {
        // Given
        User userWithoutId = new User(
                "janedoe",
                "password456",
                "Doe",
                "Jane",
                "jane.doe@example.com",
                UserRole.ROLE_BACKOFFICE
        );

        // When
        UserDTO result = userDtoMapper.toDto(userWithoutId);

        // Then
        assertNotNull(result);
        assertNull(result.id());
        assertEquals("janedoe", result.username());
        assertEquals("Jane", result.firstName());
        assertEquals("Doe", result.lastName());
    }

    @Test
    void toDto_WithAdministratorRole() {
        // Given
        User adminUser = new User(
                "admin",
                "adminPassword",
                "User",
                "Admin",
                "admin@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );
        adminUser.setId(200L);

        // When
        UserDTO result = userDtoMapper.toDto(adminUser);

        // Then
        assertNotNull(result);
        assertEquals(200L, result.id());
        assertEquals(UserRole.ROLE_ADMINISTRATOR, result.role());
    }

    @Test
    void toDto_WithBackofficeRole() {
        // Given
        User backofficeUser = new User(
                "backoffice",
                "backofficePassword",
                "Office",
                "Back",
                "backoffice@example.com",
                UserRole.ROLE_BACKOFFICE
        );
        backofficeUser.setId(300L);

        // When
        UserDTO result = userDtoMapper.toDto(backofficeUser);

        // Then
        assertNotNull(result);
        assertEquals(300L, result.id());
        assertEquals(UserRole.ROLE_BACKOFFICE, result.role());
    }

    @Test
    void toDto_WithFrontofficeRole() {
        // Given
        User frontofficeUser = new User(
                "frontoffice",
                "frontofficePassword",
                "Office",
                "Front",
                "frontoffice@example.com",
                UserRole.ROLE_FRONTOFFICE
        );
        frontofficeUser.setId(400L);

        // When
        UserDTO result = userDtoMapper.toDto(frontofficeUser);

        // Then
        assertNotNull(result);
        assertEquals(400L, result.id());
        assertEquals(UserRole.ROLE_FRONTOFFICE, result.role());
    }

    @Test
    void toDtoList_Success() {
        // Given
        User user2 = new User(
                "janedoe",
                "password456",
                "Doe",
                "Jane",
                "jane.doe@example.com",
                UserRole.ROLE_BACKOFFICE
        );
        user2.setId(101L);

        List<User> users = List.of(testUser, user2);

        // When
        List<UserDTO> result = userDtoMapper.toDtoList(users);

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(100L, result.get(0).id());
        assertEquals("johndoe", result.get(0).username());
        assertEquals(101L, result.get(1).id());
        assertEquals("janedoe", result.get(1).username());
    }

    @Test
    void toDtoList_EmptyList() {
        // Given
        List<User> emptyList = List.of();

        // When
        List<UserDTO> result = userDtoMapper.toDtoList(emptyList);

        // Then
        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    void fullName_Success() {
        // Given
        UserDTO userDTO = new UserDTO(
                100L,
                "johndoe",
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_USER
        );

        // When
        String fullName = userDTO.fullName();

        // Then
        assertEquals("John Doe", fullName);
    }

    @Test
    void debug_CheckFieldMapping() {
        // Given
        User testUser = new User(
                "johndoe",
                "password123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_USER
        );
    }
}