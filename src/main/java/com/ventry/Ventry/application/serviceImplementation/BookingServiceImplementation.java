package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.mapper.BookingDtoMapper;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.domain.booking.Participant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.Customer;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.presentation.ui.form.BookingConfirmationForm;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;

@Service
public class BookingServiceImplementation implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private BookingDtoMapper bookingDtoMapper;

    @Transactional
    @Override
    public BookingDTO createBooking(CreateBookingDTO dto) {
        Event event = eventRepository.findEventById(dto.eventId());
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        //check cap
        int availableCapacity = eventRepository.getAvailableCapacityForEvent(dto.eventId());
        if (availableCapacity - dto.numberOfParticipants() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Not enough capacity for event: " + availableCapacity);
        }

        //calc price
        BigDecimal participantsPrice = event.getPrice().multiply(new BigDecimal(dto.numberOfParticipants()));
        BigDecimal packagesPrice = event.getAdditionalPackagePrice().multiply(new BigDecimal(dto.numberOfPackages()));

        //domain booking
        Customer customer = new Customer(
                dto.customer().firstName(),
                dto.customer().lastName(),
                dto.customer().email(),
                dto.customer().phone(),
                dto.customer().address(),
                dto.customer().city(),
                dto.customer().state(),
                dto.customer().zip(),
                dto.customer().country()
        );

        Booking booking = new Booking(
                dto.eventId(),
                customer,
                LocalDateTime.now(),
                dto.paymentMethod(),
                dto.numberOfParticipants(),
                dto.numberOfPackages(),
                participantsPrice,
                packagesPrice
        );

        //save
        Booking savedBooking = bookingRepository.saveBooking(booking);

        //to dto and enrich
        return enrichBookingDto(savedBooking, bookingDtoMapper.toDto(savedBooking));
    }

    @Transactional
    @Override
    public BookingDTO findBookingById(Long bookingId) {
        Booking booking = bookingRepository.findBookingById(bookingId);
        if (booking.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found");
        }
        return enrichBookingDto(booking, bookingDtoMapper.toDto(booking));
    }

    @Transactional
    @Override
    public List<BookingDTO> findAll() {
        List<Booking> bookings = bookingRepository.findAllBookings();

        return bookings.stream().map(booking -> enrichBookingDto(booking, bookingDtoMapper.toDto(booking))).collect(Collectors.toList());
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

    //old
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
        bookingForm.setEventFreeParticipants(eventRepository.getAvailableCapacityForEvent(eventId));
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
    @Override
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

    @Transactional
    public List<ParticipantDTO> findParticipantByBookingId(Long bookingId) {

        return new ArrayList<ParticipantDTO>();
    }

    @Transactional
    public List<BookingDTO> findBookingByEventId(Long eventId) {

        return new ArrayList<BookingDTO>();
    }

}
