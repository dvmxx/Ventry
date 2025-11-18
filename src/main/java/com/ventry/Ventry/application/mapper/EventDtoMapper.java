package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class EventDtoMapper {

    @Autowired
    protected EventRepository eventRepository;

    //Domain to DTO
    @Mapping(target = "duration", expression = "java(domain.calculateEventDuration())")
    @Mapping(target = "availablePlaces", source = "domain", qualifiedByName = "getAvailablePlaces")
    @Mapping(target = "images", ignore = true)
    public abstract EventDTO toDto(Event domain);
    public abstract List<EventDTO> toDtoList(List<Event> domain);

    @Named("getAvailablePlaces")
    public int getAvailablePlaces(Event domain) {
        return eventRepository.getAvailableCapacityForEvent(domain.getId());
    }

    //DTO to Domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "eventNumber", ignore = true)
    public abstract Event toDomain(CreateEventDTO dto);
}
