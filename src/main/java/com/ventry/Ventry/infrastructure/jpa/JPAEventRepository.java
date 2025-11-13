package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.EventEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JPAEventRepository extends JpaRepository<EventEntity, Long> {

    // JPA "Derived Query"
    Optional<EventEntity> findByEventNumber (String eventNumber);

}
