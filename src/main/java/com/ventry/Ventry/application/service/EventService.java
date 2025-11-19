package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;

import java.time.LocalDate;
import java.util.List;

public interface EventService {
    EventDTO createEvent(CreateEventDTO dto);

    EventDTO findEventById(Long eventId);

    List<EventDTO> findEventByStartDate(LocalDate date);
    List<EventDTO> findAll();

    String getEventDuration(Long eventId);

    int findAvailableEventPlaces(Long eventId);

    List<String> getEventImages(Long eventId);
}
