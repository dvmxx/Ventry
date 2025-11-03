package com.ventry.Ventry.ui;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.persistence.EventRepository;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/event")
public class EventTemplateProvider {
    @Autowired
    private EventRepository eventRepository;

    @GetMapping("/list")
    public String listEvents(Model model) {
        model.addAttribute("events", eventRepository.findAll());
        return "event/event-list";
    }

    @GetMapping("/{eventId}")
    public String eventDetails(@PathVariable("eventId") Long eventId, Model model) {
        Optional<Event> eventOptional = eventRepository.findById(eventId);
        if (eventOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        model.addAttribute("event", eventOptional.get());
        return "/event/event-detail-view";
    }
}
