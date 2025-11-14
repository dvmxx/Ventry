package com.ventry.Ventry.application.service;

import com.ventry.Ventry.domain.dto.EventDTO;
import com.ventry.Ventry.domain.validation.EventValidationResult;
import com.ventry.Ventry.infrastructure.entity.EventEntity;

import java.util.List;

public interface EventService {

    public EventValidationResult saveEvent(EventDTO dto);

    public EventDTO getEmptyEventDTO();

    public EventDTO findEventByEventNumber(String eventNumber);

    public List<EventDTO> findAll();

    public String calculateEventDuration(Long eventId);

}
