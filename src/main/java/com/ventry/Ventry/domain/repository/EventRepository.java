package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.event.Event;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventRepository {
    public void saveEvent(Event event);
    public Event findByEventNumber(String eventNumber);
    public List<Event> listEvents();
}
