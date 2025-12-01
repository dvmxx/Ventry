package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingConfirmationDTO;
import com.ventry.Ventry.application.dto.booking.BookingConfirmationDTO.EventSummaryDTO;
import com.ventry.Ventry.application.dto.booking.CustomerDTO;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.event.Event;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class BookingConfirmationDtoMapper {

    public BookingConfirmationDTO toDto(Booking booking, Event event, Customer customer) {
        if (booking == null || event == null) {
            return null;
        }

        CustomerDTO customerDTO = toCustomerDto(customer);
        EventSummaryDTO eventSummaryDTO = toEventSummaryDto(event);

        BigDecimal totalPrice = booking.getParticipantsPrice().add(booking.getPackagesPrice());

        return new BookingConfirmationDTO(
                booking.getId() != null ? booking.getId().value() : null,
                generateBookingNumber(booking),
                booking.getBookingDate(),
                customerDTO,
                booking.getPaymentMethod(),
                booking.getNumberOfParticipants(),
                booking.getNumberOfPackages(),
                booking.getParticipantsPrice(),
                booking.getPackagesPrice(),
                totalPrice,
                eventSummaryDTO
        );
    }

    private CustomerDTO toCustomerDto(Customer customer) {
        if (customer == null) {
            return null;
        }

        return new CustomerDTO(
                customer.getId() != null ? customer.getId().value() : null,
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress(),
                customer.getCity(),
                customer.getState(),
                customer.getZip(),
                customer.getCountry()
        );
    }

    private EventSummaryDTO toEventSummaryDto(Event event) {
        if (event == null) {
            return null;
        }

        return new EventSummaryDTO(
                event.getId() != null ? event.getId().value() : null,
                event.getEventNumber(),
                event.getName(),
                event.getOrganizer(),
                event.getDescription(),
                event.getLocation(),
                event.getStartDate(),
                event.getEndDate(),
                event.getStartTime(),
                event.getEndTime(),
                event.calculateEventDuration(),
                event.getCategory(),
                event.getRequirement(),
                event.getEquipment(),
                event.getAdditionalPackage()
        );
    }

    private String generateBookingNumber(Booking booking) {
        if (booking.getId() == null) {
            return null;
        }
        return "BKG-" + String.format("%06d", booking.getId().value());
    }
}
