package com.ventry.Ventry.service;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.persistence.EventRepository;
import com.ventry.Ventry.ui.form.EventForm;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Transactional
    public void saveEvent(EventForm eventForm) {
        eventRepository.save(eventForm.toEvent());
    }

    @Transactional
    public Event findEventbyId(Long eventId){
        Optional<Event> eventOptional = eventRepository.findById(eventId);
        if (eventOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        return eventOptional.get(); 
    }


}
