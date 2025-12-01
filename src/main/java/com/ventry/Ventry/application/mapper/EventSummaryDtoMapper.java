package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.EventSummaryDTO;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.EventRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class EventSummaryDtoMapper {

    @Autowired
    protected EventRepository eventRepository;

    @Mapping(target = "duration", expression = "java(event.calculateEventDuration())")
    @Mapping(target = "availableCapacity", source = "event", qualifiedByName = "getAvailableCapacity")
    public abstract EventSummaryDTO toDto(Event event);

    @Named("getAvailableCapacity")
    public int getAvailableCapacity(Event event) {
        return eventRepository.getAvailableCapacityForEvent(event.getId());
    }

    protected Long map(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }
}
