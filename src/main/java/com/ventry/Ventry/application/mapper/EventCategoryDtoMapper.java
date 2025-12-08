package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.EventCategoryDTO;
import com.ventry.Ventry.application.dto.event.CreateEventCategoryDTO;
import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventCategoryId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EventCategoryDtoMapper {

    @Mapping(source = "name", target = "name")
    @Mapping(source = "id", target = "id")
    EventCategoryDTO toDto(EventCategory domain);

    List<EventCategoryDTO> toDtoList(List<EventCategory> domainList);

    @Mapping(target = "id", expression = "java(null)")
    EventCategory toDomain(CreateEventCategoryDTO dto);

    default EventCategoryId mapToEventCategoryId(Long id) {
        return id != null ? new EventCategoryId(id) : null;
    }

    default Long mapToLong(EventCategoryId id) {
        return id != null ? id.value() : null;
    }
}
