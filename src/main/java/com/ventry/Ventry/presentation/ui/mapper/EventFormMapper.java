package com.ventry.Ventry.presentation.ui.mapper;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.presentation.ui.form.EventForm;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EventFormMapper {

    //Form to DTO
    @Mapping(target = "hikingRouteId", ignore = true)
    CreateEventDTO toDto(EventForm form);
}
