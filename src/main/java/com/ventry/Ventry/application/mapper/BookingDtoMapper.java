package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.Booking.BookingPriceDetails;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.CustomerRepository;
import com.ventry.Ventry.domain.repository.ParticipantRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class BookingDtoMapper {

    @Autowired
    protected ParticipantRepository participantRepository;

    @Autowired
    protected CustomerRepository customerRepository;

    @Autowired
    protected CustomerDtoMapper customerDtoMapper;

    //Domain to DTO
    @Mapping(target = "customer", expression = "java(customerDtoMapper.toDto(customerRepository.findCustomerById(domain.getCustomerId())))")
    @Mapping(target = "numberOfParticipants", expression = "java(domain.getNumberOfParticipants())")
    @Mapping(target = "bookingPrice", source = "bookingPrice")
    @Mapping(target = "participantsPrice", expression = "java(bookingPriceDetails(domain).participantsPrice())")
    @Mapping(target = "packagesPrice", expression = "java(bookingPriceDetails(domain).packagesPrice())")
    @Mapping(target = "totalPrice", expression = "java(bookingPriceDetails(domain).totalPrice())")
    @Mapping(target = "checkedIn", ignore = true)
    @Mapping(target = "checkedOut", ignore = true)
    public abstract BookingDTO toDto(Booking domain);
    public abstract List<BookingDTO> toDtoList(List<Booking> domain);

    //DTO to domain
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "customerId", ignore = true)
    @Mapping(target = "bookingDate", ignore = true)
    @Mapping(target = "participants", ignore = true)
    @Mapping(target = "bookingPrice", ignore = true)
    public abstract Booking toDomain(CreateBookingDTO dto);

    protected EventId mapToEventId(Long id) {
        return id != null ? new EventId(id) : null;
    }

    protected Long mapEventIdToLong(EventId eventId) {
        return eventId != null ? eventId.value() : null;
    }

    protected BookingId mapToBookingId(Long id) {
        return id != null ? new BookingId(id) : null;
    }

    protected Long mapBookingIdToLong(BookingId bookingId) {
        return bookingId != null ? bookingId.value() : null;
    }

    protected CustomerId mapToCustomerId(Long id) {
        return id != null ? new CustomerId(id) : null;
    }

    protected Long mapCustomerIdToLong(CustomerId customerId) {
        return customerId != null ? customerId.value() : null;
    }

    protected BookingPriceDetails bookingPriceDetails(Booking booking) {
        List<Participant> participants = participantRepository.findByBookingId(booking.getId());
        return booking.calculatePrice(participants);
    }
}
