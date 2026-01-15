package com.ventry.Ventry.presentation.ui.template;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventCategoryDTO;
import com.ventry.Ventry.application.dto.hiking.HikingRouteDTO;
import com.ventry.Ventry.application.service.EventCategoryService;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.application.service.HikingRouteService;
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
import com.ventry.Ventry.application.exception.InvalidDateRangeException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
@RequestMapping("/events")
public class EventTemplateProvider {

    private static final Logger logger = LoggerFactory.getLogger(EventTemplateProvider.class);

    @Autowired
    EventService eventService;

    @Autowired
    EventCategoryService eventCategoryService;

    @Autowired
    EventFormMapper eventFormMapper;

    @Autowired
    HikingRouteService hikingRouteService;

    @ModelAttribute("eventCategories")
    public List<EventCategoryDTO> populateEventCategories() {
        List<EventCategoryDTO> eventCategories = eventCategoryService.findAll();
        logger.info("Event Categories: {}", eventCategories);
        return eventCategories;
    }

    @ModelAttribute("hikingRoutes")
    public List<HikingRouteDTO> populateHikingRoutes() {
        try {
            List<HikingRouteDTO> routes = hikingRouteService.getAllRoutes();
            logger.info("HikingRoutes: {}", routes.size());
            return routes;
        } catch (Exception e) {
            logger.warn("Could not fetch hiking routes: {}", e.getMessage());
            return List.of(); //empty list if neo4j not running
        }
    }

    @GetMapping()
    public String listEvents(Model model) {
        model.addAttribute("events", eventService.findAll(null));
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
        try {
            eventService.createEvent(dto);
        } catch (InvalidDateRangeException e) {
            bindingResult.rejectValue("startDate", "date.range", e.getMessage());
            bindingResult.rejectValue("endDate", "date.range", e.getMessage());
            return "event/event-form";
        }
        return "redirect:/events";
    }

    @GetMapping("/{eventId}")
    public String eventDetails(@PathVariable("eventId") Long eventId, Model model) {
        model.addAttribute("event", eventService.findEventById(eventId));
        return "event/event-detail-view";
    }
}
