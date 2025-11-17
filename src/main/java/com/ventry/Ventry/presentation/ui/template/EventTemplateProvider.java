package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.presentation.ui.form.EventForm;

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

    @Autowired
    EventService eventService;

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
        if (bindingResult.hasErrors()) {
            return "event/event-form";
        }

        // convert to DTO
        CreateEventDTO dto = new CreateEventDTO(
                eventForm.getName(),
                eventForm.getDescription(),
                eventForm.getOrganizer(),
                eventForm.getLocation(),
                eventForm.getStartDate(),
                eventForm.getEndDate(),
                eventForm.getStartTime(),
                eventForm.getEndTime(),
                eventForm.getPrice(),
                eventForm.getCategory(),
                eventForm.getMinParticipants(),
                eventForm.getMaxParticipants(),
                eventForm.getRequirement(),
                eventForm.getEquipment(),
                eventForm.getAdditionalPackage()
        );

        eventService.createEvent(dto);
        return "redirect:/event/list";
    }

    @GetMapping("/{eventId}")
    public String eventDetails(@PathVariable("eventId") Long eventId, Model model) {
        model.addAttribute("event", eventService.findEventById(eventId));
        model.addAttribute("eventDuration", eventService.getEventDuration(eventId));
        model.addAttribute("available", eventService.findAvailableEventPlaces(eventId));
        return "/event/event-detail-view";
    }
}
