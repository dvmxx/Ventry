package com.ventry.Ventry.presentation;

import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.application.service.EventServiceImplementation;
import com.ventry.Ventry.presentation.form.EventForm;
import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/event")
public class EventTemplateProvider {

    private final EventService eventService;

    public EventTemplateProvider(EventServiceImplementation eventServiceImplementation) {
        this.eventService = eventServiceImplementation;
    }

    @GetMapping("/list")
    public String listEvents(Model model) {
        model.addAttribute("events", eventService.findAll());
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

    @GetMapping("/{eventNumber}")
    public String eventDetails(@PathVariable("eventNumber") String eventNumber, Model model) {
        model.addAttribute("event", eventService.findEventbyNumber(eventNumber));
        model.addAttribute("eventDuration", eventService.calculateEventDuration(eventNumber));
        model.addAttribute("available", eventService.findAvailableEventPlaces(eventNumber));
        return "/event/event-detail-view";
    }
}
