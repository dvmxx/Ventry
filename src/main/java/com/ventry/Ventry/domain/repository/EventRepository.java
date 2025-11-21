package com.ventry.Ventry.domain.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.event.Event;

@Repository
public interface EventRepository {
    public Event saveEvent(Event event);

    public Event findEventById(Long eventId);

    public List<Event> findEventByStartDate(LocalDate startDate);

    public List<Event> listAllEvents();

    public int getAvailableCapacityForEvent(Long eventD);
}
