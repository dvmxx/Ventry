package com.ventry.Ventry.application.service;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.EventEntity;
import com.ventry.Ventry.presentation.form.BookingForm;
import com.ventry.Ventry.infrastructure.entity.CustomerEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPACustomerRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAEventRepository;
import com.ventry.Ventry.presentation.form.BookingConfirmationForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class BookingServiceImplementation {

    @Autowired
    private JPABookingRepository bookingRepository;

    @Autowired
    private JPACustomerRepository JPACustomerRepository;

    @Autowired
    private JPAEventRepository JPAEventRepository;

    @Autowired
    private EventServiceImplementation eventService;

    @Transactional
    public BookingForm getEventSummery(BookingForm bookingForm, Long eventId) {

        Optional<EventEntity> test = JPAEventRepository.findById(eventId);
        EventEntity eventEntity = test.orElseThrow(() -> new RuntimeException("Event not found!"));

        bookingForm.setEventId(eventEntity.getId());
        bookingForm.setEventName(eventEntity.getName());
        bookingForm.setEventOrganizer(eventEntity.getOrganizer());
        bookingForm.setEventDescription(eventEntity.getDescription());
        bookingForm.setEventCategory(eventEntity.getCategory());
        bookingForm.setEventStartDate(eventEntity.getStartDate());
        bookingForm.setEventStartTime(eventEntity.getStartTime());
        bookingForm.setEventEndDate(eventEntity.getEndDate());
        bookingForm.setEventEndTime(eventEntity.getEndTime());
        bookingForm.setEventDuration(eventService.calculateEventDuration(eventId));
        bookingForm.setEventLocation(eventEntity.getLocation());
        bookingForm.setEventMaxParticipants(eventEntity.getMaxParticipants());
        bookingForm.setEventFreeParticipants(eventService.findAvailableEventPlaces(eventId));
        bookingForm.setEventPrice(eventEntity.getPrice());
        bookingForm.setEventRequirement(eventEntity.getRequirement());
        bookingForm.setEventEquipment(eventEntity.getEquipment());
        bookingForm.setEventAdditionalPackage(eventEntity.getAdditionalPackage());

        bookingForm.setParticipants(1);
        bookingForm.setAdditionalPackageAmount(0);
        bookingForm.setPrice(eventEntity.getPrice());
        bookingForm.setEventAdditionalPackagePrice(eventEntity.getAdditionalPackagePrice());
        bookingForm.setPackagePrice(new BigDecimal("0.0"));
        bookingForm.setParticipantPrice(eventEntity.getPrice());


        return bookingForm;
    }

    @Transactional
    public Long saveBooking(BookingForm bookingForm, Long eventId) {


        CustomerEntity customerEntity = new CustomerEntity(bookingForm.getFirstName(), bookingForm.getLastName(), bookingForm.getEmail(),
                                         bookingForm.getPhone(), bookingForm.getAddress(), bookingForm.getCity(),
                                         bookingForm.getState(), bookingForm.getZip(), bookingForm.getCountry());

        Optional<EventEntity> test = JPAEventRepository.findById(eventId);
        EventEntity eventEntity = test.orElseThrow(() -> new RuntimeException("Event not found!"));

        int bookedParticipants = bookingRepository.sumParticipantsByEventId(eventEntity.getId());

        if (bookedParticipants + bookingForm.getParticipants() > eventEntity.getMaxParticipants()) {
            throw new RuntimeException("Not enough free places...");
        }

        BookingEntity bookingEntity = new BookingEntity(bookingForm.getParticipants(), bookingForm.getAdditionalPackageAmount(),
                                      eventEntity.getPrice().multiply(new BigDecimal(bookingForm.getParticipants())),
                                      eventEntity.getAdditionalPackagePrice().multiply(new BigDecimal(bookingForm.getAdditionalPackageAmount())),
                        "Visa", LocalDate.now().toEpochDay(), customerEntity, eventEntity);

        JPACustomerRepository.save(customerEntity);
        bookingRepository.save(bookingEntity);

        System.out.println("Booking ID: " + bookingEntity.getId());


        return bookingEntity.getId();
    }

    @Transactional
    public BookingConfirmationForm getBookingSummery(Long bookingId) {

        Optional<BookingEntity> testBooking = bookingRepository.findById(bookingId);
        BookingEntity bookingEntity = testBooking.orElseThrow(() -> new RuntimeException("Booking not found!"));

        BookingConfirmationForm bookingConfirmationForm = new BookingConfirmationForm();

        bookingConfirmationForm.setBookingId(bookingEntity.getId());
        bookingConfirmationForm.setParticipants(bookingEntity.getNumberOfParticipants());
        bookingConfirmationForm.setAdditionalPackageAmount(bookingEntity.getNumberOfPackages());
        bookingConfirmationForm.setParticipantPrice(bookingEntity.getParticipantsPrice());
        bookingConfirmationForm.setPackagePrice(bookingEntity.getPackagesPrice());
        bookingConfirmationForm.setPrice(bookingEntity.getParticipantsPrice().add(bookingEntity.getPackagesPrice()));

        bookingConfirmationForm.setFirstName(bookingEntity.getCustomer().getFirstName());
        bookingConfirmationForm.setLastName(bookingEntity.getCustomer().getLastName());
        bookingConfirmationForm.setEmail(bookingEntity.getCustomer().getEmail());
        bookingConfirmationForm.setPhone(bookingEntity.getCustomer().getPhone());
        bookingConfirmationForm.setAddress(bookingEntity.getCustomer().getAddress());
        bookingConfirmationForm.setCity(bookingEntity.getCustomer().getCity());
        bookingConfirmationForm.setState(bookingEntity.getCustomer().getState());
        bookingConfirmationForm.setZip(bookingEntity.getCustomer().getZip());
        bookingConfirmationForm.setCountry(bookingEntity.getCustomer().getCountry());

        bookingConfirmationForm.setEventName(bookingEntity.getEvent().getName());
        bookingConfirmationForm.setEventLocation(bookingEntity.getEvent().getLocation());
        bookingConfirmationForm.setEventOrganizer(bookingEntity.getEvent().getOrganizer());
        bookingConfirmationForm.setEventCategory(bookingEntity.getEvent().getCategory());
        bookingConfirmationForm.setEventStartDate(bookingEntity.getEvent().getStartDate());
        bookingConfirmationForm.setEventStartTime(bookingEntity.getEvent().getStartTime());
        bookingConfirmationForm.setEventDuration(eventService.calculateEventDuration(bookingEntity.getEvent().getId()));
        bookingConfirmationForm.setEventAdditionalPackage(bookingEntity.getEvent().getAdditionalPackage());

        return bookingConfirmationForm;
    }
}

