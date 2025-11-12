package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.dto.EventDTO;
import com.ventry.Ventry.domain.model.Event;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository {
    public void save(Event event);
    public Event findByNumber(String eventNumber);
    public List<Event> findAll();
}
