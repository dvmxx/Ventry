package com.ventry.Ventry.infrastructure.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;

import java.util.List;

@Mapper(componentModel = "spring", uses = { CustomerEntityMapper.class })
public interface BookingEntityMapper {

    @Mapping(target = "id", ignore = true)
    // @Mapping(source = "eventId", target = "eventId")
    BookingEntity toEntity(Booking domain);

    Booking toDomain(BookingEntity entity);

    List<Booking> toDomainList(List<BookingEntity> entityList);
}
