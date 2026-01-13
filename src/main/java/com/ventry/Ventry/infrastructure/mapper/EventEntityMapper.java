package com.ventry.Ventry.infrastructure.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.event.EventCategoryId;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.infrastructure.entity.EventEntity;

@Mapper(componentModel = "spring")
public interface EventEntityMapper {

    @Mapping(target = "id", source = "id", qualifiedByName = "mapToLong")
    @Mapping(target = "categoryId", source = "categoryId", qualifiedByName = "mapCategoryIdToLong")
    @Mapping(target = "additionalPackageIds", source = "additionalPackages")
    EventEntity toEntity(Event domain);

    @Mapping(target = "id", source = "id", qualifiedByName = "mapToEventId")
    @Mapping(target = "categoryId", source = "categoryId", qualifiedByName = "mapToEventCategoryId")
    @Mapping(target = "additionalPackages", source = "additionalPackageIds")
    @Mapping(target = "hikingRouteId", ignore = true)
    Event toDomain(EventEntity entity);

    List<Event> toDomainList(List<EventEntity> entityList);

    @Named("mapToEventId")
    default EventId mapToEventId(Long id) {
        return id != null ? new EventId(id) : null;
    }

    @Named("mapToLong")
    default Long mapToLong(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }

    @Named("mapToEventCategoryId")
    default EventCategoryId mapToEventCategoryId(Long id) {
        return id != null ? new EventCategoryId(id) : null;
    }

    @Named("mapCategoryIdToLong")
    default Long mapCategoryIdToLong(EventCategoryId categoryId) {
        return categoryId != null ? categoryId.value() : null;
    }

    default List<Long> mapAdditionalPackageIdsToLongs(List<AdditionalPackageId> packageIds) {
        if (packageIds == null) {
            return new ArrayList<>();
        }
        return packageIds.stream()
                .map(AdditionalPackageId::value)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    default List<AdditionalPackageId> mapLongsToAdditionalPackageIds(List<Long> ids) {
        if (ids == null) {
            return new ArrayList<>();
        }
        return ids.stream()
                .map(AdditionalPackageId::new)
                .collect(Collectors.toCollection(ArrayList::new));
    }
}