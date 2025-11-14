package com.ventry.Ventry.presentation;

import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.application.service.EventServiceImplementation;
import com.ventry.Ventry.domain.dto.EventDTO;
import com.ventry.Ventry.domain.validation.EventValidationResult;
import com.ventry.Ventry.presentation.form.EventForm;
import jakarta.validation.Valid;
import java.lang.Object;

import org.springframework.orm.ObjectRetrievalFailureException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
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
    public String createEvent(Model model) {

        model.addAttribute("event", eventService.getEmptyEventDTO());
        return "event/event-form";
    }

    @PostMapping("/create")
    public String saveEvent(Model model) {

        Object eventObjct= model.getAttribute("event");
        EventDTO dto;
        if(eventObjct instanceof EventDTO) {
            dto = (EventDTO) eventObjct;

            EventValidationResult validation = eventService.saveEvent(dto);
            if(validation.isSuccess()) {
                return "redirect:/event/list";
            }

            model.addAttribute("validation", validation);
            return "event/event-form";
        }
        else {
            throw new RuntimeException("Failed to retrieve EventDTO from model attribute 'event'");
        }
    }

    @GetMapping("/{eventNumber}")
    public String eventDetails(@PathVariable("eventNumber") String eventNumber, Model model) {
        model.addAttribute("event", eventService.f);
        model.addAttribute("eventDuration", eventService.calculateEventDuration(eventNumber));
        model.addAttribute("available", eventService.findAvailableEventPlaces(eventNumber));
        return "/event/event-detail-view";
    }
}
