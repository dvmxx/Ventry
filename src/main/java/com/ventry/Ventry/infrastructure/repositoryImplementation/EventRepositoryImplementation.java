package com.ventry.Ventry.infrastructure.repositoryImplementation;

import java.util.*;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;

public class EventRepositoryImplementation implements EventRepository {

    @Override
    public Event saveEvent(Event event) {
        // Save event
        // Add mapping

        return event;
    }

    @Override
    public Event findEventById(Long eventId) {
        // Add mapping to domain class
        return new Event();
    }

    @Override
    public List<Event> listAllEvents() {

        // Add mapping for events
        List<Event> eventList = new ArrayList<Event>();
        eventList.add(new Event());
        return eventList;
    }
}
