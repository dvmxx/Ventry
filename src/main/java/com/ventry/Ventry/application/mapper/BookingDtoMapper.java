package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.domain.booking.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CustomerDtoMapper.class})
public interface BookingDtoMapper {

    //Domain to DTO
    @Mapping(target = "totalPrice", ignore = true)
    BookingDTO toDto(Booking domain);
    List<BookingDTO> toDtoList(List<Booking> domain);

    //DTO to domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "bookingDate", ignore = true)
    @Mapping(target = "participantsPrice", ignore = true)
    @Mapping(target = "packagesPrice", ignore = true)
    Booking toDomain(CreateBookingDTO dto);
}
