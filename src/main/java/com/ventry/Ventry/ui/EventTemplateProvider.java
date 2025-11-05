package com.ventry.Ventry.ui;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.persistence.EventRepository;
import com.ventry.Ventry.service.EventService;
import com.ventry.Ventry.ui.form.EventForm;
import jakarta.validation.Valid;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/event")
public class EventTemplateProvider {
    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private EventService eventService;

    @GetMapping("/list")
    public String listEvents(Model model) {
        model.addAttribute("events", eventRepository.findAll());
        return "event/event-list";
    }

    @GetMapping("/create")
    public String createEvent(EventForm eventForm) {
        return "event/event-form";
    }

    @PostMapping("/create")
    public String saveEvent(@Valid EventForm eventForm, BindingResult bindingResult) {
        if(bindingResult.hasErrors()) {
            return "event/event-form";
        }

        eventService.saveEvent(eventForm);

        return "redirect:/event/list";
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
