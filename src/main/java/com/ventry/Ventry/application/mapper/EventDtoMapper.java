package com.ventry.Ventry.application.mapper;


import com.ventry.Ventry.domain.dto.EventDTO;
import com.ventry.Ventry.domain.event.Event;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventDtoMapper {

    EventDTO toDTO(Event domain);

    Event toDomainFromDTO(EventDTO dto);
}
