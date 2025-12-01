package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.event.EventId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class BookingDtoMapper {

    //Domain to DTO
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "totalPrice", expression = "java(domain.getParticipantsPrice().add(domain.getPackagesPrice()))")
    public abstract BookingDTO toDto(Booking domain);
    public abstract List<BookingDTO> toDtoList(List<Booking> domain);

    //DTO to domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customerId", ignore = true)
    @Mapping(target = "bookingDate", ignore = true)
    @Mapping(target = "participantsPrice", ignore = true)
    @Mapping(target = "packagesPrice", ignore = true)
    public abstract Booking toDomain(CreateBookingDTO dto);

    protected EventId mapToEventId(Long id) {
        return id != null ? new EventId(id) : null;
    }

    protected Long mapEventIdToLong(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }

    protected com.ventry.Ventry.domain.booking.BookingId mapToBookingId(Long id) {
        return id != null ? new com.ventry.Ventry.domain.booking.BookingId(id) : null;
    }

    protected Long mapBookingIdToLong(com.ventry.Ventry.domain.booking.BookingId bookingId) {
        return bookingId != null ? bookingId.value() : null;
    }

    protected com.ventry.Ventry.domain.customer.CustomerId mapToCustomerId(Long id) {
        return id != null ? new com.ventry.Ventry.domain.customer.CustomerId(id) : null;
    }

    protected Long mapCustomerIdToLong(com.ventry.Ventry.domain.customer.CustomerId customerId) {
        return customerId != null ? customerId.value() : null;
    }
}
