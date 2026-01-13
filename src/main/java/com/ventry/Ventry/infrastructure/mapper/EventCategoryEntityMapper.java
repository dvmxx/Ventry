package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventCategoryId;
import com.ventry.Ventry.infrastructure.entity.EventCategoryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventCategoryEntityMapper {

    @Mapping(target = "id", ignore = true)
    EventCategoryEntity toEntity(EventCategory domain);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "description", source = "description")
    EventCategory toDomain(EventCategoryEntity entity);

    List<EventCategory> toDomainList(List<EventCategoryEntity> entityList);

    default EventCategoryId mapToEventCategoryId(Long id) {
        return id != null ? new EventCategoryId(id) : null;
    }

    default Long mapToLong(EventCategoryId id) {
        return id != null ? id.value() : null;
    }
}
