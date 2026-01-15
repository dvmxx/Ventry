package com.ventry.Ventry.presentation.rest;

import java.util.List;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.application.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/event")
public class EventRestController {

    @Autowired
    EventService eventService; // instead of repo

    @GetMapping("/List")
    public List<EventDTO> getEventList(@RequestParam(required = false) String name) {
        if (name != null && !name.isEmpty()) {
            return eventService.findByName(name, null);
        }
        return eventService.findAll(null); // for dtos
    }

    @GetMapping("/{id}")
    public EventDTO getEvent(@PathVariable Long id) {
        return eventService.findEventById(id);
    }

    @PostMapping
    public EventDTO createEvent(@Valid @RequestBody CreateEventDTO dto) {
        return eventService.createEvent(dto);
    }
}
