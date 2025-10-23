package com.ventry.Ventry.presistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.model.Event;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

}
