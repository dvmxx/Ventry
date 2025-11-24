package com.ventry.Ventry.infrastructure.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ventry.Ventry.infrastructure.entity.UserEntity;

public interface JPAUserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUserName(String username);

    boolean existsByUsername(String username);
}
