package com.ventry.Ventry.presentation.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;

@RestController
@RequestMapping("/api/event")
public class EventRestController {

    private final EventRepository eventRepository;

    public EventRestController(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    // @Autowired
    // EventRepository eventRepository;

    @GetMapping("/getList")
    public List<Event> getEventList() {
        return eventRepository.listAllEvents();
    }
}
