package com.ventry.Ventry.application.service;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import com.ventry.Ventry.infrastructure.entity.EventEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAEventRepository;
import com.ventry.Ventry.presentation.form.BookingConfirmationForm;
import com.ventry.Ventry.presentation.form.BookingForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class BookingServiceImpl {

    @Autowired
    private JPABookingRepository bookingRepository;

    @Autowired
    private JPACustomerRepository customerRepository;

    @Autowired
    private JPAEventRepository eventRepository;

    @Autowired
    private EventServiceImpl eventService;

    @Transactional
    public BookingForm getEventSummery(BookingForm bookingForm, Long eventId) {

        Optional<EventEntity> test = eventRepository.findById(eventId);
        EventEntity event = test.orElseThrow(() -> new RuntimeException("Event not found!"));

        bookingForm.setEventId(event.getId());
        bookingForm.setEventName(event.getName());
        bookingForm.setEventOrganizer(event.getOrganizer());
        bookingForm.setEventDescription(event.getDescription());
        bookingForm.setEventCategory(event.getCategory());
        bookingForm.setEventStartDate(event.getStartDate());
        bookingForm.setEventStartTime(event.getStartTime());
        bookingForm.setEventEndDate(event.getEndDate());
        bookingForm.setEventEndTime(event.getEndTime());
        bookingForm.setEventDuration(eventService.calculateEventDuration(eventId));
        bookingForm.setEventLocation(event.getLocation());
        bookingForm.setEventMaxParticipants(event.getMaxParticipants());
        bookingForm.setEventFreeParticipants(eventService.findAvailableEventPlaces(eventId));
        bookingForm.setEventPrice(event.getPrice());
        bookingForm.setEventRequirement(event.getRequirement());
        bookingForm.setEventEquipment(event.getEquipment());
        bookingForm.setEventAdditionalPackage(event.getAdditionalPackage());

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

        CustomerEntity customer = new CustomerEntity(bookingForm.getFirstName(), bookingForm.getLastName(),
                bookingForm.getEmail(),
                bookingForm.getPhone(), bookingForm.getAddress(), bookingForm.getCity(),
                bookingForm.getState(), bookingForm.getZip(), bookingForm.getCountry());

        Optional<EventEntity> test = eventRepository.findById(eventId);
        EventEntity event = test.orElseThrow(() -> new RuntimeException("Event not found!"));

        int bookedParticipants = bookingRepository.sumParticipantsByEventId(event.getId());

        if (bookedParticipants + bookingForm.getParticipants() > event.getMaxParticipants()) {
            throw new RuntimeException("Not enough free places...");
        }

        BookingEntity booking = new BookingEntity(bookingForm.getParticipants(),
                bookingForm.getAdditionalPackageAmount(),
                event.getPrice().multiply(new BigDecimal(bookingForm.getParticipants())),
                event.getAdditionalPackagePrice().multiply(new BigDecimal(bookingForm.getAdditionalPackageAmount())),
                "Visa", LocalDate.now().toEpochDay(), customer, event);

        customerRepository.save(customer);
        bookingRepository.save(booking);

        System.out.println("Booking ID: " + booking.getId());

        return booking.getId();
    }

    @Transactional
    public BookingConfirmationForm getBookingSummery(Long bookingId) {

        Optional<BookingEntity> testBooking = bookingRepository.findById(bookingId);
        BookingEntity booking = testBooking.orElseThrow(() -> new RuntimeException("Booking not found!"));

        BookingConfirmationForm bookingConfirmationForm = new BookingConfirmationForm();

        bookingConfirmationForm.setBookingId(booking.getId());
        bookingConfirmationForm.setParticipants(booking.getNumberOfParticipants());
        bookingConfirmationForm.setAdditionalPackageAmount(booking.getNumberOfPackages());
        bookingConfirmationForm.setParticipantPrice(booking.getParticipantsPrice());
        bookingConfirmationForm.setPackagePrice(booking.getPackagesPrice());
        bookingConfirmationForm.setPrice(booking.getParticipantsPrice().add(booking.getPackagesPrice()));

        bookingConfirmationForm.setFirstName(booking.getCustomer().getFirstName());
        bookingConfirmationForm.setLastName(booking.getCustomer().getLastName());
        bookingConfirmationForm.setEmail(booking.getCustomer().getEmail());
        bookingConfirmationForm.setPhone(booking.getCustomer().getPhone());
        bookingConfirmationForm.setAddress(booking.getCustomer().getAddress());
        bookingConfirmationForm.setCity(booking.getCustomer().getCity());
        bookingConfirmationForm.setState(booking.getCustomer().getState());
        bookingConfirmationForm.setZip(booking.getCustomer().getZip());
        bookingConfirmationForm.setCountry(booking.getCustomer().getCountry());

        bookingConfirmationForm.setEventName(booking.getEvent().getName());
        bookingConfirmationForm.setEventLocation(booking.getEvent().getLocation());
        bookingConfirmationForm.setEventOrganizer(booking.getEvent().getOrganizer());
        bookingConfirmationForm.setEventCategory(booking.getEvent().getCategory());
        bookingConfirmationForm.setEventStartDate(booking.getEvent().getStartDate());
        bookingConfirmationForm.setEventStartTime(booking.getEvent().getStartTime());
        bookingConfirmationForm.setEventDuration(eventService.calculateEventDuration(booking.getEvent().getId()));
        bookingConfirmationForm.setEventAdditionalPackage(booking.getEvent().getAdditionalPackage());

        return bookingConfirmationForm;
    }
}
