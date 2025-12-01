package com.ventry.Ventry.infrastructure.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.infrastructure.entity.EventEntity;

@Mapper(componentModel = "spring")
public interface EventEntityMapper {

    @Mapping(target = "id", ignore = true)
    EventEntity toEntity(Event domain);

    @Mapping(target = "eventNumber", ignore = true)
    Event toDomain(EventEntity entity);

    List<Event> toDomainList(List<EventEntity> entityList);

    default EventId mapToEventId(Long id) {
        return id != null ? new EventId(id) : null;
    }

    default Long mapToLong(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }
}
