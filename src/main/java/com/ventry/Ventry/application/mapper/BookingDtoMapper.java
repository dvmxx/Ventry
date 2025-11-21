package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.domain.booking.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CustomerDtoMapper.class})
public abstract class BookingDtoMapper {

    //Domain to DTO
    @Mapping(target = "totalPrice", expression = "java(domain.getParticipantsPrice().add(domain.getPackagesPrice()))")
    public abstract BookingDTO toDto(Booking domain);
    public abstract List<BookingDTO> toDtoList(List<Booking> domain);

    //DTO to domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "bookingDate", ignore = true)
    @Mapping(target = "participantsPrice", ignore = true)
    @Mapping(target = "packagesPrice", ignore = true)
    public abstract Booking toDomain(CreateBookingDTO dto);
}
