package com.ventry.Ventry.presentation.rest;

import java.util.List;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.application.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;

@RestController
@RequestMapping("/api/event")
public class EventRestController {

    @Autowired
    EventService eventService; //instead of repo

    @GetMapping("/List")
    public List<EventDTO> getEventList() {
        return eventService.findAll(); //for dtos
    }

    @GetMapping("/{id}")
    public EventDTO getEvent(@PathVariable Long id) {
        return eventService.findEventById(id);
    }

    @PostMapping
    public EventDTO createEvent(@RequestBody CreateEventDTO dto) {
        return eventService.createEvent(dto);
    }
}
