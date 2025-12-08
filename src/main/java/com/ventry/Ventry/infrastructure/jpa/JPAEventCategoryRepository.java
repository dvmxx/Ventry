package com.ventry.Ventry.infrastructure.jpa;

import com.ventry.Ventry.infrastructure.entity.EventCategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JPAEventCategoryRepository extends JpaRepository<EventCategoryEntity, Long> {
}
