package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.user.CreateUserDTO;
import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.application.exception.UserAlreadyExistsException;
import com.ventry.Ventry.application.exception.UserNotFoundException;
import com.ventry.Ventry.application.mapper.UserDtoMapper;
import com.ventry.Ventry.application.service.UserService;
import com.ventry.Ventry.domain.repository.UserRepository;
import com.ventry.Ventry.domain.user.User;
import com.ventry.Ventry.domain.user.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepository userRepository; //connection to domain interface

    @Autowired
    private UserDtoMapper userDtoMapper; //mapping to dto's

    @Autowired
    private PasswordEncoder passwordEncoder; //to encode the password before saving

    @Transactional(readOnly = true)
    @Override
    public List<UserDTO> findAllUsers() {
        return userDtoMapper.toDtoList(userRepository.findAll());
    }

    @Transactional(readOnly = true)
    @Override
    public UserDTO findUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return userDtoMapper.toDto(user);
    }

    @Transactional
    @Override
    public UserDTO updateUser(Long id, UpdateUserDTO dto) {
        //get user from db
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        // Update der Domain-Properties
        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());
        user.setEmail(dto.email());
        user.setRole(dto.role());

        User updatedUser = userRepository.save(user);
        return userDtoMapper.toDto(updatedUser);
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }

    @Transactional
    @Override
    public UserDTO createUser(CreateUserDTO dto) {
        //check if username is already taken
        if (userRepository.findByUsername(dto.username()).isPresent()) {
            throw new UserAlreadyExistsException(dto.username());
        }

        // Erstellen des Domain-Objekts (Reihenfolge laut deinem Domain-Konstruktor: username, password, lastName, firstName, email, role)
        User domainUser = new User(
                dto.username(),
                passwordEncoder.encode(dto.password()), //password is encoded
                dto.lastName(),
                dto.firstName(),
                dto.email(),
                UserRole.ROLE_USER //default user role
        );

        //saves user (repository turns user in entity)
        User savedUser = userRepository.save(domainUser);
        return userDtoMapper.toDto(savedUser); //returns dto
    }

}
