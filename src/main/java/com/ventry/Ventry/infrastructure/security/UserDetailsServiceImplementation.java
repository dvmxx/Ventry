package com.ventry.Ventry.infrastructure.security;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ventry.Ventry.infrastructure.entity.UserEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAUserRepository;

import io.jsonwebtoken.lang.Collections;

@Service
public class UserDetailsServiceImplementation implements UserDetailsService {

    @Autowired
    private JPAUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByUserName(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
        return new User(
                user.getUsername(),
                user.getPassword(),
                Collections.emptyList()); // Add user-roles here
    }
}
