package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.user.UpdateUserDTO;
import com.ventry.Ventry.application.dto.user.UserDTO;
import com.ventry.Ventry.application.exception.UserNotFoundException;
import com.ventry.Ventry.application.mapper.UserDtoMapper;
import com.ventry.Ventry.application.service.UserService;
import com.ventry.Ventry.security.user.JPASecurityUserRepository;
import com.ventry.Ventry.security.user.SecurityUserEntity;
import com.ventry.Ventry.security.user.SecurityUserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private JPASecurityUserRepository userRepository;

    @Autowired
    private UserDtoMapper userDtoMapper;

    @Transactional(readOnly = true)
    @Override
    public List<UserDTO> findAllUsers() {
        List<SecurityUserEntity> users = userRepository.findAll();
        return userDtoMapper.toDtoList(users);
    }

    @Transactional(readOnly = true)
    @Override
    public UserDTO findUserById(Long id) {
        SecurityUserEntity user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));
        return userDtoMapper.toDto(user);
    }

    @Transactional
    @Override
    public UserDTO updateUser(Long id, UpdateUserDTO dto) {
        SecurityUserEntity user = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException(id));

        //Update user props
        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());
        user.setEmail(dto.email());
        user.setRole(dto.role());

        SecurityUserEntity updatedUser = userRepository.save(user);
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
}
