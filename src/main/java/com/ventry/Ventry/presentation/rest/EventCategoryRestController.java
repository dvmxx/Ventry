package com.ventry.Ventry.presentation.rest;

import com.ventry.Ventry.application.dto.event.EventCategoryDTO;
import com.ventry.Ventry.application.dto.event.CreateEventCategoryDTO;
import com.ventry.Ventry.application.service.EventCategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/event-category")
public class EventCategoryRestController {

    @Autowired
    EventCategoryService eventCategoryService;

    @GetMapping("/list")
    public List<EventCategoryDTO> getAllEventCategories() {
        return eventCategoryService.findAll();
    }

    @GetMapping("/{id}")
    public EventCategoryDTO getEventCategory(@PathVariable Long id) {
        return eventCategoryService.findById(id);
    }

    @PostMapping
    public EventCategoryDTO createEventCategory(@Valid @RequestBody CreateEventCategoryDTO dto) {
        return eventCategoryService.create(dto);
    }

    @DeleteMapping("/{id}")
    public void deleteEventCategory(@PathVariable Long id) {
        eventCategoryService.delete(id);
    }
}
