package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.user.CreateUserDTO;
import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.application.exception.UserAlreadyExistsException;
import com.ventry.Ventry.application.exception.UserNotFoundException;
import com.ventry.Ventry.application.mapper.UserDtoMapper;
import com.ventry.Ventry.domain.repository.UserRepository;
import com.ventry.Ventry.domain.user.User;
import com.ventry.Ventry.domain.user.UserRole;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplementationTest {

    @InjectMocks
    private UserServiceImplementation userService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserDtoMapper userDtoMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    private User testUser;
    private UserDTO testUserDTO;
    private CreateUserDTO createUserDTO;
    private UpdateUserDTO updateUserDTO;

    @BeforeEach
    void init() {
        // Given: Set up test data
        testUser = new User(
                "johndoe",
                "encodedPassword123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_USER
        );
        testUser.setId(1L);

        testUserDTO = new UserDTO(
                1L,
                "johndoe",
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_USER
        );

        createUserDTO = new CreateUserDTO(
                "johndoe",
                "password123",
                "John",
                "Doe",
                "john.doe@example.com"
        );

        updateUserDTO = new UpdateUserDTO(
                "Jane",
                "Smith",
                "jane.smith@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );
    }

    @Test
    void createUser_Success() {
        // Given
        when(userRepository.findByUsername("johndoe")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword123");
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        when(userDtoMapper.toDto(testUser)).thenReturn(testUserDTO);

        // When
        UserDTO result = userService.createUser(createUserDTO);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("johndoe", result.username());
        assertEquals("John", result.firstName());
        assertEquals("Doe", result.lastName());
        assertEquals("john.doe@example.com", result.email());
        assertEquals(UserRole.ROLE_USER, result.role());

        verify(userRepository).findByUsername("johndoe");
        verify(passwordEncoder).encode("password123");
        verify(userRepository).save(any(User.class));
        verify(userDtoMapper).toDto(testUser);
    }

    @Test
    void createUser_UsernameAlreadyExists() {
        // Given
        when(userRepository.findByUsername("johndoe")).thenReturn(Optional.of(testUser));

        // When & Then
        assertThrows(UserAlreadyExistsException.class, () -> {
            userService.createUser(createUserDTO);
        });

        verify(userRepository).findByUsername("johndoe");
        verify(userRepository, never()).save(any(User.class));
        verify(passwordEncoder, never()).encode(anyString());
    }

    @Test
    void findUserById_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userDtoMapper.toDto(testUser)).thenReturn(testUserDTO);

        // When
        UserDTO result = userService.findUserById(1L);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("johndoe", result.username());

        verify(userRepository).findById(1L);
        verify(userDtoMapper).toDto(testUser);
    }

    @Test
    void findUserById_NotFound() {
        // Given
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(UserNotFoundException.class, () -> {
            userService.findUserById(999L);
        });

        verify(userRepository).findById(999L);
        verify(userDtoMapper, never()).toDto(any(User.class));
    }

    @Test
    void findAllUsers_Success() {
        // Given
        User user2 = new User(
                "janedoe",
                "encodedPassword456",
                "Doe",
                "Jane",
                "jane.doe@example.com",
                UserRole.ROLE_BACKOFFICE
        );
        user2.setId(2L);

        UserDTO userDTO2 = new UserDTO(
                2L,
                "janedoe",
                "Jane",
                "Doe",
                "jane.doe@example.com",
                UserRole.ROLE_BACKOFFICE
        );

        List<User> users = List.of(testUser, user2);
        List<UserDTO> userDTOs = List.of(testUserDTO, userDTO2);

        when(userRepository.findAll()).thenReturn(users);
        when(userDtoMapper.toDtoList(users)).thenReturn(userDTOs);

        // When
        List<UserDTO> result = userService.findAllUsers();

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(1L, result.get(0).id());
        assertEquals(2L, result.get(1).id());

        verify(userRepository).findAll();
        verify(userDtoMapper).toDtoList(users);
    }

    @Test
    void findAllUsers_EmptyList() {
        // Given
        when(userRepository.findAll()).thenReturn(List.of());

        // When
        List<UserDTO> result = userService.findAllUsers();

        // Then
        assertNotNull(result); // empty list, not null
        assertEquals(0, result.size());

        verify(userRepository).findAll();
    }

    @Test
    void updateUser_Success() {
        // Given
        User updatedUser = new User(
                "johndoe",
                "encodedPassword123",
                "Smith",
                "Jane",
                "jane.smith@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );
        updatedUser.setId(1L);

        UserDTO updatedUserDTO = new UserDTO(
                1L,
                "johndoe",
                "Jane",
                "Smith",
                "jane.smith@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );

        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);
        when(userDtoMapper.toDto(updatedUser)).thenReturn(updatedUserDTO);

        // When
        UserDTO result = userService.updateUser(1L, updateUserDTO);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.id());
        assertEquals("Jane", result.firstName());
        assertEquals("Smith", result.lastName());
        assertEquals("jane.smith@example.com", result.email());
        assertEquals(UserRole.ROLE_ADMINISTRATOR, result.role());

        verify(userRepository).findById(1L);
        verify(userRepository).save(any(User.class));
        verify(userDtoMapper).toDto(updatedUser);
    }

    @Test
    void updateUser_NotFound() {
        // Given
        when(userRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(UserNotFoundException.class, () -> {
            userService.updateUser(999L, updateUserDTO);
        });

        verify(userRepository).findById(999L);
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void updateUser_ChangeRole_ToAdministrator() {
        // Given
        UpdateUserDTO adminUpdateDTO = new UpdateUserDTO(
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );

        User updatedUser = new User(
                "johndoe",
                "encodedPassword123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );
        updatedUser.setId(1L);

        UserDTO updatedUserDTO = new UserDTO(
                1L,
                "johndoe",
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_ADMINISTRATOR
        );

        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);
        when(userDtoMapper.toDto(updatedUser)).thenReturn(updatedUserDTO);

        // When
        UserDTO result = userService.updateUser(1L, adminUpdateDTO);

        // Then
        assertEquals(UserRole.ROLE_ADMINISTRATOR, result.role());

        verify(userRepository).findById(1L);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void updateUser_ChangeRole_ToBackoffice() {
        // Given
        UpdateUserDTO backofficeUpdateDTO = new UpdateUserDTO(
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_BACKOFFICE
        );

        User updatedUser = new User(
                "johndoe",
                "encodedPassword123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_BACKOFFICE
        );
        updatedUser.setId(1L);

        UserDTO updatedUserDTO = new UserDTO(
                1L,
                "johndoe",
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_BACKOFFICE
        );

        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);
        when(userDtoMapper.toDto(updatedUser)).thenReturn(updatedUserDTO);

        // When
        UserDTO result = userService.updateUser(1L, backofficeUpdateDTO);

        // Then
        assertEquals(UserRole.ROLE_BACKOFFICE, result.role());

        verify(userRepository).findById(1L);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void updateUser_ChangeRole_ToFrontoffice() {
        // Given
        UpdateUserDTO frontofficeUpdateDTO = new UpdateUserDTO(
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_FRONTOFFICE
        );

        User updatedUser = new User(
                "johndoe",
                "encodedPassword123",
                "Doe",
                "John",
                "john.doe@example.com",
                UserRole.ROLE_FRONTOFFICE
        );
        updatedUser.setId(1L);

        UserDTO updatedUserDTO = new UserDTO(
                1L,
                "johndoe",
                "John",
                "Doe",
                "john.doe@example.com",
                UserRole.ROLE_FRONTOFFICE
        );

        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);
        when(userDtoMapper.toDto(updatedUser)).thenReturn(updatedUserDTO);

        // When
        UserDTO result = userService.updateUser(1L, frontofficeUpdateDTO);

        // Then
        assertEquals(UserRole.ROLE_FRONTOFFICE, result.role());

        verify(userRepository).findById(1L);
        verify(userRepository).save(any(User.class));
    }

    @Test
    void deleteUser_Success() {
        // Given
        when(userRepository.existsById(1L)).thenReturn(true);
        doNothing().when(userRepository).deleteById(1L);

        // When
        userService.deleteUser(1L);

        // Then
        verify(userRepository).existsById(1L);
        verify(userRepository).deleteById(1L);
    }

    @Test
    void deleteUser_NotFound() {
        // Given
        when(userRepository.existsById(999L)).thenReturn(false);

        // When & Then
        assertThrows(UserNotFoundException.class, () -> {
            userService.deleteUser(999L);
        });

        verify(userRepository).existsById(999L);
        verify(userRepository, never()).deleteById(anyLong());
    }
}