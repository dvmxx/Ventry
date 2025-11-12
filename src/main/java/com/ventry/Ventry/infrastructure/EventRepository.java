package com.ventry.Ventry.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.infrastructure.entity.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

}
