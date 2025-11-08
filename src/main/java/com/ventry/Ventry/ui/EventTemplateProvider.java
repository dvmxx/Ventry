package com.ventry.Ventry.ui;

import com.ventry.Ventry.service.EventServiceImpl;
import com.ventry.Ventry.ui.form.EventForm;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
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

    private final EventServiceImpl eventServiceImpl;

    public EventTemplateProvider(EventServiceImpl eventServiceImpl) {
        this.eventServiceImpl = eventServiceImpl;
    }

    @GetMapping("/list")
    public String listEvents(Model model) {
        model.addAttribute("events", eventServiceImpl.findAll());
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
        eventServiceImpl.saveEvent(eventForm);
        return "redirect:/event/list";
    }

    @GetMapping("/{eventId}")
    public String eventDetails(@PathVariable("eventId") Long eventId, Model model) {
        model.addAttribute("event", eventServiceImpl.findEventbyId(eventId));
        model.addAttribute("eventDuration", eventServiceImpl.calculateEventDuration(eventId));
        model.addAttribute("available", eventServiceImpl.findAvailableEventPlaces(eventId));
        return "/event/event-detail-view";
    }
}
