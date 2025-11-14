package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.presentation.service.EventService;
import com.ventry.Ventry.presentation.ui.form.EventForm;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EventServiceImplementation implements EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    BookingRepository bookingRepository;

    @Transactional
    @Override
    public void saveEvent(EventForm eventForm) {
        eventRepository.saveEvent(eventForm.toEvent());
    }

    @Transactional
    @Override
    public Event findEventbyId(Long eventId) {
        Event event = eventRepository.findEventById(eventId);
        // Check if event is empty
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        return event;
    }

    @Transactional
    @Override
    public List<Event> findAll() {
        return eventRepository.listAllEvents();
    }

    @Transactional
    @Override
    public String getEventDuration(Long eventId) {
        return eventRepository.findEventById(eventId).calculateEventDuration();
    }

    @Transactional
    @Override
    public int findAvailableEventPlaces(Long eventId) {
        return eventRepository.getAvailableCapacityForEvent(eventId);
    }
}
