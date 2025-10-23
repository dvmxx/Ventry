package com.ventry.Ventry.rest;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.presistence.EventRepository;

@RestController
@RequestMapping("/event")
public class EventRestController {
    @Autowired
    private EventRepository _repository;

    @PostMapping("/create")
    public Event createEvent(@RequestBody Event event) {
        Event tmpEvent = new Event(event.getEventName(), event.getEventDescription());
        return _repository.save(tmpEvent);
    }

    @GetMapping("/get")
    public List<Event> getEvents() {
        return _repository.findAll();
    }

}
