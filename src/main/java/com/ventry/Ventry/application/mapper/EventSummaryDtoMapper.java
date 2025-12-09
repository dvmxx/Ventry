package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.EventSummaryDTO;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.EventCategoryRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring")
public abstract class EventSummaryDtoMapper {

    @Autowired
    protected EventRepository eventRepository;

    @Autowired
    protected EventCategoryRepository eventCategoryRepository;

    @Autowired
    protected com.ventry.Ventry.infrastructure.jpa.JPAEventCategoryRepository jpaEventCategoryRepository;

    @Mapping(target = "duration", expression = "java(event.calculateEventDuration())")
    @Mapping(target = "availableCapacity", source = "event", qualifiedByName = "getAvailableCapacity")
    @Mapping(target = "category", source = "event", qualifiedByName = "getCategoryName")
    @Mapping(target = "additionalPackage", ignore = true)
    @Mapping(target = "additionalPackagePrice", ignore = true)
    public abstract EventSummaryDTO toDto(Event event);

    @Named("getAvailableCapacity")
    public int getAvailableCapacity(Event event) {
        return eventRepository.getAvailableCapacityForEvent(event.getId());
    }

    @Named("getCategoryName")
    public String getCategoryName(Event event) {
        if (event.getCategoryId() == null) {
            return null;
        }
        try {
            var categoryEntity = jpaEventCategoryRepository.findById(event.getCategoryId().value());
            return categoryEntity.map(entity -> entity.getName()).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    protected Long map(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }
}
