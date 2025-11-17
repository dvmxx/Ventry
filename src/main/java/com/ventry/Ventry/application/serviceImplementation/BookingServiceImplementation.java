package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.mapper.BookingDtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.Customer;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.presentation.ui.form.BookingConfirmationForm;
import com.ventry.Ventry.presentation.ui.form.BookingForm;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class BookingServiceImplementation {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private BookingDtoMapper bookingDtoMapper;

    @Transactional
    public BookingForm getEventSummary(BookingForm bookingForm, Long eventId) {

        Event event = eventRepository.findEventById(eventId);
        if (event.isEmpty()) {
            throw new RuntimeException("Booking not found!");
        }

        // Event display information
        bookingForm.setEventId(event.getId());
        bookingForm.setEventName(event.getName());
        bookingForm.setEventOrganizer(event.getOrganizer());
        bookingForm.setEventDescription(event.getDescription());
        bookingForm.setEventCategory(event.getCategory());
        bookingForm.setEventStartDate(event.getStartDate());
        bookingForm.setEventStartTime(event.getStartTime());
        bookingForm.setEventEndDate(event.getEndDate());
        bookingForm.setEventEndTime(event.getEndTime());
        bookingForm.setEventDuration(event.calculateEventDuration());
        bookingForm.setEventLocation(event.getLocation());
        bookingForm.setEventMaxParticipants(event.getMaxParticipants());
        bookingForm.setEventFreeParticipants(eventService.findAvailableEventPlaces(eventId));
        bookingForm.setEventPrice(event.getPrice());
        bookingForm.setEventRequirement(event.getRequirement());
        bookingForm.setEventEquipment(event.getEquipment());
        bookingForm.setEventAdditionalPackage(event.getAdditionalPackage());

        // Default values for inputs
        bookingForm.setParticipants(1);
        bookingForm.setAdditionalPackageAmount(0);
        bookingForm.setPrice(event.getPrice());
        bookingForm.setEventAdditionalPackagePrice(event.getAdditionalPackagePrice());
        bookingForm.setPackagePrice(new BigDecimal("0.0"));
        bookingForm.setParticipantPrice(event.getPrice());

        return bookingForm;
    }

    @Transactional
    public Long saveBooking(BookingForm bookingForm, Long eventId) {

        Customer customer = new Customer(
                bookingForm.getFirstName(),
                bookingForm.getLastName(),
                bookingForm.getEmail(),
                bookingForm.getPhone(),
                bookingForm.getAddress(),
                bookingForm.getCity(),
                bookingForm.getState(),
                bookingForm.getZip(),
                bookingForm.getCountry());

        // Check if event exists
        Event event = eventRepository.findEventById(eventId);
        if (event.isEmpty()) {
            throw new RuntimeException("Event not found!");
        }

        // Check if event capacity is enough
        int eventCurrentCapacity = eventRepository.getAvailableCapacityForEvent(eventId);
        if (eventCurrentCapacity - bookingForm.getParticipants() < 0) {
            throw new RuntimeException("The event does not have enough capacity!");
        }

        // Create and save new booking object
        Booking booking = new Booking(eventId,
                customer,
                LocalDateTime.now(),
                "Visa",
                bookingForm.getParticipants(),
                bookingForm.getAdditionalPackageAmount(),
                event.getPrice().multiply(new BigDecimal(bookingForm.getParticipants())),
                event.getAdditionalPackagePrice().multiply(new BigDecimal(bookingForm.getAdditionalPackageAmount())));

        booking = bookingRepository.saveBooking(booking);
        return booking.getId();
    }

    @Transactional
    public BookingConfirmationForm getBookingSummery(Long bookingId) {

        // Get booking and check if it exists
        Booking booking = bookingRepository.findBookingById(bookingId);
        if (booking.isEmpty()) {
            throw new RuntimeException("Booking not found!");
        }

        System.out.println("-----------------");
        System.out.println("-----------------");
        System.out.println("-----------------");
        System.out.println("-----------------");
        System.out.println("-----------------");
        System.out.println("-----------------");
        System.out.println("Booking Event Id:" + booking.getEventId());

        // Get event for booking
        Event event = eventRepository.findEventById(booking.getEventId());
        if (event.isEmpty()) {
            throw new RuntimeException("Event for the booking does not exist!");
        }

        BookingConfirmationForm bookingConfirmationForm = new BookingConfirmationForm();

        // Set booking information
        bookingConfirmationForm.setBookingId(booking.getId());
        bookingConfirmationForm.setParticipants(booking.getNumberOfParticipants());
        bookingConfirmationForm.setAdditionalPackageAmount(booking.getNumberOfPackages());
        bookingConfirmationForm.setParticipantPrice(booking.getParticipantsPrice());
        bookingConfirmationForm.setPackagePrice(booking.getPackagesPrice());
        bookingConfirmationForm.setPrice(booking.getParticipantsPrice().add(booking.getPackagesPrice()));

        // Set customer information
        bookingConfirmationForm.setFirstName(booking.getCustomer().getFirstName());
        bookingConfirmationForm.setLastName(booking.getCustomer().getLastName());
        bookingConfirmationForm.setEmail(booking.getCustomer().getEmail());
        bookingConfirmationForm.setPhone(booking.getCustomer().getPhone());
        bookingConfirmationForm.setAddress(booking.getCustomer().getAddress());
        bookingConfirmationForm.setCity(booking.getCustomer().getCity());
        bookingConfirmationForm.setState(booking.getCustomer().getState());
        bookingConfirmationForm.setZip(booking.getCustomer().getZip());
        bookingConfirmationForm.setCountry(booking.getCustomer().getCountry());

        // Set event information
        bookingConfirmationForm.setEventName(event.getName());
        bookingConfirmationForm.setEventLocation(event.getLocation());
        bookingConfirmationForm.setEventOrganizer(event.getOrganizer());
        bookingConfirmationForm.setEventCategory(event.getCategory());
        bookingConfirmationForm.setEventStartDate(event.getStartDate());
        bookingConfirmationForm.setEventStartTime(event.getStartTime());
        bookingConfirmationForm.setEventDuration(event.calculateEventDuration());
        bookingConfirmationForm.setEventAdditionalPackage(event.getAdditionalPackage());

        return bookingConfirmationForm;
    }

    //helper
    private BookingDTO enrichBookingDto(Booking booking, BookingDTO dto) {
        BigDecimal totalPrice = booking.getParticipantsPrice().add(booking.getPackagesPrice());

        return new BookingDTO(
                dto.id(),
                dto.eventId(),
                dto.customer(),
                dto.bookingDate(),
                dto.paymentMethod(),
                dto.numberOfParticipants(),
                dto.numberOfPackages(),
                dto.participantsPrice(),
                dto.packagesPrice(),
                totalPrice
        );
    }
}
