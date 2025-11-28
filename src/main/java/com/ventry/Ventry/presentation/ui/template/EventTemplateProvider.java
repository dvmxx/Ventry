package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.presentation.ui.form.EventForm;
import com.ventry.Ventry.presentation.ui.mapper.EventFormMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/events")
public class EventTemplateProvider {

    @Autowired
    EventService eventService;

    @Autowired
    EventFormMapper eventFormMapper;

    @ModelAttribute("eventCategories")
    public EventCategory[] populateEventCategories() {
        return eventService.getEventCategories();
    }

    @GetMapping()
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

        CreateEventDTO dto = eventFormMapper.toDto(eventForm);
        eventService.createEvent(dto);
        return "redirect:/events";
    }

    @GetMapping("/{eventId}")
    public String eventDetails(@PathVariable("eventId") Long eventId, Model model) {
        model.addAttribute("event", eventService.findEventById(eventId));
        return "/event/event-detail-view";
    }
}
