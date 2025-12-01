package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class EventDtoMapper {

    @Autowired
    protected EventRepository eventRepository;

    @Lazy
    @Autowired
    protected EventService eventService;

    //Domain to DTO
    @Mapping(target = "duration", expression = "java(domain.calculateEventDuration())")
    @Mapping(target = "availablePlaces", source = "domain", qualifiedByName = "getAvailablePlaces")
    @Mapping(target = "images", source = "domain", qualifiedByName = "getEventImages")
    public abstract EventDTO toDto(Event domain);

    public abstract List<EventDTO> toDtoList(List<Event> domain);

    @Named("getAvailablePlaces")
    public int getAvailablePlaces(Event domain) {
        return eventRepository.getAvailableCapacityForEvent(domain.getId());
    }

    @Named("getEventImages")
    public List<String> getEventImages(Event domain) {
        return eventService.getEventImages(domain.getId());
    }

    //DTO to Domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "eventNumber", ignore = true)
    public abstract Event toDomain(CreateEventDTO dto);

    protected com.ventry.Ventry.domain.event.EventId mapToEventId(Long id) {
        return id != null ? new com.ventry.Ventry.domain.event.EventId(id) : null;
    }

    protected Long mapToLong(com.ventry.Ventry.domain.event.EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }
}
