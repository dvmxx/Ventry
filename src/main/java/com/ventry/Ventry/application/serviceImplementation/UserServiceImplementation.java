package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.application.mapper.UserDtoMapper;
import com.ventry.Ventry.application.service.UserService;
import com.ventry.Ventry.security.user.JPAUserRepository;
import com.ventry.Ventry.security.user.UserEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private JPAUserRepository userRepository;

    @Autowired
    private UserDtoMapper userDtoMapper;

    @Transactional(readOnly = true)
    @Override
    public List<UserDTO> findAllUsers() {
        List<UserEntity> users = userRepository.findAll();
        return userDtoMapper.toDtoList(users);
    }

    @Transactional(readOnly = true)
    @Override
    public UserDTO findUserById(Long id) {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        return userDtoMapper.toDto(user);
    }

    @Transactional
    @Override
    public UserDTO updateUser(Long id, UpdateUserDTO dto) {
        UserEntity user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        //Update user props
        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());
        user.setEmail(dto.email());
        user.setRole(dto.role());

        UserEntity updatedUser = userRepository.save(user);
        return userDtoMapper.toDto(updatedUser);
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        userRepository.deleteById(id);
    }
}
