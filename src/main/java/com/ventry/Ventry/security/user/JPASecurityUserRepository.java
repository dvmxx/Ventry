package com.ventry.Ventry.security.user;

import com.ventry.Ventry.infrastructure.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JPASecurityUserRepository extends JpaRepository<SecurityUserEntity, Long> {
    UserEntity findByUsername(String username);

    boolean existsByUsername(String username);
}
