package com.ventry.Ventry.infrastructure.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;

@Mapper(componentModel = "spring", uses = { CustomerEntityMapper.class })
public interface BookingEntityMapper {

    @Mapping(target = "id", ignore = true)
    // @Mapping(source = "eventId", target = "eventId")
    BookingEntity toEntity(Booking domain);

    @Mapping(source = "id", target = "bookingNumber")
    Booking toDomain(BookingEntity entity);
}
