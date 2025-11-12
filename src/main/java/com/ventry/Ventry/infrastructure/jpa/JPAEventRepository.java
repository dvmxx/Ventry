package com.ventry.Ventry.infrastructure.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.infrastructure.entity.Event;

@Repository
public interface JPAEventRepository extends JpaRepository<Event, Long> {

}
