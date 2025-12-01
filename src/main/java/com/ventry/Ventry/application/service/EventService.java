package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventId;

import java.time.LocalDate;
import java.util.List;

public interface EventService {
    EventDTO createEvent(CreateEventDTO dto);

    EventDTO findEventById(Long eventId);

    List<EventDTO> findEventByStartDate(LocalDate date);

    List<EventDTO> findAll();

    List<String> getEventImages(EventId eventId);

    EventCategory[] getEventCategories();
}
