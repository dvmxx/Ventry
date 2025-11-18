package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.domain.event.Event;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventDtoMapper {

    //Domain to DTO
    @Mapping(target = "duration", ignore = true)
    @Mapping(target = "availablePlaces", ignore = true)
    EventDTO toDto(Event domain);
    List<EventDTO> toDtoList(List<Event> domain);

    //DTO to Domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "eventNumber", ignore = true)
    @Mapping(target = "additionalPackagePrice", ignore = true)
    Event toDomain(CreateEventDTO dto);
}
