package com.ventry.Ventry.application.service;

import com.ventry.Ventry.infrastructure.entity.Booking;
import com.ventry.Ventry.infrastructure.entity.Customer;
import com.ventry.Ventry.infrastructure.entity.Event;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAEventRepository;
import com.ventry.Ventry.domain.dto.BookingConfirmationDTO;
import com.ventry.Ventry.domain.dto.BookingDTO;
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
    private JPACustomerRepository JPACustomerRepository;

    @Autowired
    private JPAEventRepository JPAEventRepository;

    @Autowired
    private EventServiceImpl eventService;

    @Transactional
    public BookingDTO getEventSummery(BookingDTO bookingDTO, Long eventId) {

        Optional<Event> test = JPAEventRepository.findById(eventId);
        Event event = test.orElseThrow(() -> new RuntimeException("Event not found!"));

        bookingDTO.setEventId(event.getId());
        bookingDTO.setEventName(event.getName());
        bookingDTO.setEventOrganizer(event.getOrganizer());
        bookingDTO.setEventDescription(event.getDescription());
        bookingDTO.setEventCategory(event.getCategory());
        bookingDTO.setEventStartDate(event.getStartDate());
        bookingDTO.setEventStartTime(event.getStartTime());
        bookingDTO.setEventEndDate(event.getEndDate());
        bookingDTO.setEventEndTime(event.getEndTime());
        bookingDTO.setEventDuration(eventService.calculateEventDuration(eventId));
        bookingDTO.setEventLocation(event.getLocation());
        bookingDTO.setEventMaxParticipants(event.getMaxParticipants());
        bookingDTO.setEventFreeParticipants(eventService.findAvailableEventPlaces(eventId));
        bookingDTO.setEventPrice(event.getPrice());
        bookingDTO.setEventRequirement(event.getRequirement());
        bookingDTO.setEventEquipment(event.getEquipment());
        bookingDTO.setEventAdditionalPackage(event.getAdditionalPackage());

        bookingDTO.setParticipants(1);
        bookingDTO.setAdditionalPackageAmount(0);
        bookingDTO.setPrice(event.getPrice());
        bookingDTO.setEventAdditionalPackagePrice(event.getAdditionalPackagePrice());
        bookingDTO.setPackagePrice(new BigDecimal("0.0"));
        bookingDTO.setParticipantPrice(event.getPrice());


        return bookingDTO;
    }

    @Transactional
    public Long saveBooking(BookingDTO bookingDTO, Long eventId) {


        Customer customer = new Customer(bookingDTO.getFirstName(), bookingDTO.getLastName(), bookingDTO.getEmail(),
                                         bookingDTO.getPhone(), bookingDTO.getAddress(), bookingDTO.getCity(),
                                         bookingDTO.getState(), bookingDTO.getZip(), bookingDTO.getCountry());

        Optional<Event> test = JPAEventRepository.findById(eventId);
        Event event = test.orElseThrow(() -> new RuntimeException("Event not found!"));

        int bookedParticipants = bookingRepository.sumParticipantsByEventId(event.getId());

        if (bookedParticipants + bookingDTO.getParticipants() > event.getMaxParticipants()) {
            throw new RuntimeException("Not enough free places...");
        }

        Booking booking = new Booking(bookingDTO.getParticipants(), bookingDTO.getAdditionalPackageAmount(),
                                      event.getPrice().multiply(new BigDecimal(bookingDTO.getParticipants())),
                                      event.getAdditionalPackagePrice().multiply(new BigDecimal(bookingDTO.getAdditionalPackageAmount())),
                        "Visa", LocalDate.now().toEpochDay(), customer, event);

        JPACustomerRepository.save(customer);
        bookingRepository.save(booking);

        System.out.println("Booking ID: " + booking.getId());


        return booking.getId();
    }

    @Transactional
    public BookingConfirmationDTO getBookingSummery(Long bookingId) {

        Optional<Booking> testBooking = bookingRepository.findById(bookingId);
        Booking booking = testBooking.orElseThrow(() -> new RuntimeException("Booking not found!"));

        BookingConfirmationDTO bookingConfirmationDTO = new BookingConfirmationDTO();

        bookingConfirmationDTO.setBookingId(booking.getId());
        bookingConfirmationDTO.setParticipants(booking.getNumberOfParticipants());
        bookingConfirmationDTO.setAdditionalPackageAmount(booking.getNumberOfPackages());
        bookingConfirmationDTO.setParticipantPrice(booking.getParticipantsPrice());
        bookingConfirmationDTO.setPackagePrice(booking.getPackagesPrice());
        bookingConfirmationDTO.setPrice(booking.getParticipantsPrice().add(booking.getPackagesPrice()));

        bookingConfirmationDTO.setFirstName(booking.getCustomer().getFirstName());
        bookingConfirmationDTO.setLastName(booking.getCustomer().getLastName());
        bookingConfirmationDTO.setEmail(booking.getCustomer().getEmail());
        bookingConfirmationDTO.setPhone(booking.getCustomer().getPhone());
        bookingConfirmationDTO.setAddress(booking.getCustomer().getAddress());
        bookingConfirmationDTO.setCity(booking.getCustomer().getCity());
        bookingConfirmationDTO.setState(booking.getCustomer().getState());
        bookingConfirmationDTO.setZip(booking.getCustomer().getZip());
        bookingConfirmationDTO.setCountry(booking.getCustomer().getCountry());

        bookingConfirmationDTO.setEventName(booking.getEvent().getName());
        bookingConfirmationDTO.setEventLocation(booking.getEvent().getLocation());
        bookingConfirmationDTO.setEventOrganizer(booking.getEvent().getOrganizer());
        bookingConfirmationDTO.setEventCategory(booking.getEvent().getCategory());
        bookingConfirmationDTO.setEventStartDate(booking.getEvent().getStartDate());
        bookingConfirmationDTO.setEventStartTime(booking.getEvent().getStartTime());
        bookingConfirmationDTO.setEventDuration(eventService.calculateEventDuration(booking.getEvent().getId()));
        bookingConfirmationDTO.setEventAdditionalPackage(booking.getEvent().getAdditionalPackage());

        return bookingConfirmationDTO;
    }
}

