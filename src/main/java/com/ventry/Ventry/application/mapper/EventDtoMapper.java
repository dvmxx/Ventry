package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventCategoryId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.EventCategoryRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class EventDtoMapper {

    @Autowired
    protected EventRepository eventRepository;

    @Lazy
    @Autowired
    protected EventService eventService;

    @Autowired
    protected EventCategoryRepository eventCategoryRepository;

    @Autowired
    protected com.ventry.Ventry.infrastructure.jpa.JPAEventCategoryRepository jpaEventCategoryRepository;

    //Domain to DTO
    @Mapping(target = "duration", expression = "java(domain.calculateEventDuration())")
    @Mapping(target = "availablePlaces", source = "domain", qualifiedByName = "getAvailablePlaces")
    @Mapping(target = "images", source = "domain", qualifiedByName = "getEventImages")
    @Mapping(target = "categoryName", source = "domain", qualifiedByName = "getCategoryName")
    @Mapping(target = "additionalPackageIds", expression = "java(mapAdditionalPackageIdsToLongs(domain.getAdditionalPackages()))")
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

    @Named("getCategoryName")
    public String getCategoryName(Event domain) {
        if (domain.getCategoryId() == null) {
            return null;
        }
        try {
            var categoryEntity = jpaEventCategoryRepository.findById(domain.getCategoryId().value());
            return categoryEntity.map(entity -> entity.getName()).orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    //DTO to Domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "eventNumber", ignore = true)
    @Mapping(target = "additionalPackages", ignore = true)
    public abstract Event toDomain(CreateEventDTO dto);

    protected EventId mapToEventId(Long id) {
        return id != null ? new EventId(id) : null;
    }

    protected Long mapToLong(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }

    protected EventCategoryId mapToEventCategoryId(Long id) {
        return id != null ? new EventCategoryId(id) : null;
    }

    protected Long mapToLong(EventCategoryId eventCategoryId) {
        return eventCategoryId != null ? eventCategoryId.value() : null;
    }

    protected List<AdditionalPackageId> mapToAdditionalPackageIds(List<Long> ids) {
        return ids != null ? ids.stream()
                .map(AdditionalPackageId::new)
                .collect(Collectors.toList()) : new ArrayList<>();
    }

    protected List<Long> mapAdditionalPackageIdsToLongs(List<AdditionalPackageId> packageIds) {
        return packageIds != null ? packageIds.stream()
                .map(AdditionalPackageId::value)
                .collect(Collectors.toList()) : new ArrayList<>();
    }

    // Mapping for HikingRouteId
    protected String mapHikingRouteIdToString(com.ventry.Ventry.domain.hiking.HikingRouteId hikingRouteId) {
        return hikingRouteId != null ? hikingRouteId.value() : null;
    }

    protected com.ventry.Ventry.domain.hiking.HikingRouteId mapStringToHikingRouteId(String hikingRouteId) {
        return hikingRouteId != null && !hikingRouteId.isBlank() ? com.ventry.Ventry.domain.hiking.HikingRouteId.of(hikingRouteId) : null;
    }
}
