package com.ventry.Ventry.service;

import com.ventry.Ventry.persistence.EventRepository;
import com.ventry.Ventry.ui.form.EventForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Transactional
    public void saveEvent(EventForm eventForm) {
        eventRepository.save(eventForm.toEvent());
    }

}
