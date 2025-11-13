package com.ventry.Ventry.application.mapper;


import com.ventry.Ventry.domain.dto.BookingDTO;
import com.ventry.Ventry.domain.booking.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingDtoMapper {

    @Mapping(target = "customerNumber", source = "domain.customer.customerNumber")  // Nur IDs im DTO
    @Mapping(target = "eventNumber", source = "domain.event.eventNumber")
    BookingDTO toDTO(Booking domain);

    Booking toDomainFromDTO(BookingDTO dto);

}
