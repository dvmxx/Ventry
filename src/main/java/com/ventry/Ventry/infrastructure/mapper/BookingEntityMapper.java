package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.ParticipantId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface BookingEntityMapper {

    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "customerId", ignore = true)
    @Mapping(target = "bookingPrice", source = "bookingPrice")
    @Mapping(target = "participantIds", ignore = true)
    BookingEntity toEntity(Booking domain);

    @AfterMapping
    default void mapParticipantIdsToEntity(Booking domain, @MappingTarget BookingEntity entity) {
        entity.setParticipantIds(mapParticipantIdsToLongs(domain.getParticipants()));
    }

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "participants", ignore = true)
    @Mapping(target = "bookingPrice", source = "bookingPrice")
    @Mapping(target = "selectedPathDifficulty", ignore = true)
    Booking toDomain(BookingEntity entity);

    @AfterMapping
    default void mapParticipantsToDomain(BookingEntity entity, @MappingTarget Booking domain) {
        List<ParticipantId> participantIds = mapLongsToParticipantIds(entity.getParticipantIds());
        participantIds.forEach(domain::addParticipant);
    }

    List<Booking> toDomainList(List<BookingEntity> entityList);

    default BookingId mapToBookingId(Long id) {
        return id != null ? new BookingId(id) : null;
    }

    default Long mapBookingIdToLong(BookingId bookingId) {
        return bookingId != null ? bookingId.value() : null;
    }

    default CustomerId mapToCustomerId(Long id) {
        return id != null ? new CustomerId(id) : null;
    }

    default Long mapCustomerIdToLong(CustomerId customerId) {
        return customerId != null ? customerId.value() : null;
    }

    default EventId mapToEventId(Long id) {
        return id != null ? new EventId(id) : null;
    }

    default Long mapEventIdToLong(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }

    default List<Long> mapParticipantIdsToLongs(List<ParticipantId> participantIds) {
        return participantIds != null ? participantIds.stream()
                .map(ParticipantId::value)
                .collect(Collectors.toList()) : new ArrayList<>();
    }

    default List<ParticipantId> mapLongsToParticipantIds(List<Long> ids) {
        return ids != null ? ids.stream()
                .map(ParticipantId::new)
                .collect(Collectors.toList()) : new ArrayList<>();
    }
}
