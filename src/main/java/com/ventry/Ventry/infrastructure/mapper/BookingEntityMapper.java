package com.ventry.Ventry.infrastructure.mapper;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookingEntityMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customer", ignore = true)
    BookingEntity toEntity(Booking domain);

    @Mapping(source = "customer.id", target = "customerId")
    Booking toDomain(BookingEntity entity);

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
}
