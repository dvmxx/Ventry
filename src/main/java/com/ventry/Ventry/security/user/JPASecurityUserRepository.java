package com.ventry.Ventry.security.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JPASecurityUserRepository extends JpaRepository<SecurityUserEntity, Long> {
    SecurityUserEntity findByUsername(String username);

    boolean existsByUsername(String username);
}
