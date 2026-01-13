package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CheckInBookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.CustomerRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class CheckInDtoMapper {

    @Autowired
    CustomerRepository customerRepository;

    //Domain to DTO
    @Mapping(target = "firstName", source = "customerId", qualifiedByName = "getCustomerFirstName")
    @Mapping(target = "lastName", source = "customerId", qualifiedByName = "getCustomerLastName")
    @Mapping(target = "numberOfPackages", ignore = true)
    public abstract CheckInBookingDTO toDto(Booking domain);
    public abstract List<CheckInBookingDTO> toDtoList(List<Booking> domain);


    protected Long mapBookingIdToLong(BookingId bookingId) {
        return bookingId != null ? bookingId.value() : null;
    }

    protected Long mapEventIdToLong(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }

    @Named("getCustomerFirstName")
    String getCustomerFirstName(CustomerId customerId) {

        return customerRepository.findCustomerById(customerId).getFirstName();
    }

    @Named("getCustomerLastName")
    String getCustomerLastName(CustomerId customerId) {

        return customerRepository.findCustomerById(customerId).getLastName();
    }
}
