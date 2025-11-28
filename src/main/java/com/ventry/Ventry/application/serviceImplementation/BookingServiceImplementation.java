package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.booking.BookingConfirmationDTO;
import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.ParticipantDTO;
import com.ventry.Ventry.application.mapper.BookingConfirmationDtoMapper;
import com.ventry.Ventry.application.mapper.BookingDtoMapper;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import com.ventry.Ventry.presentation.ui.mapper.BookingFormMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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

    @Autowired
    private BookingConfirmationDtoMapper bookingConfirmationDtoMapper;

    @Autowired
    private BookingFormMapper bookingFormMapper;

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

        //map dto to domain
        Booking booking = bookingDtoMapper.toDomain(dto);
        booking.setBookingDate(LocalDateTime.now());
        booking.setParticipantsPrice(participantsPrice);
        booking.setPackagesPrice(packagesPrice);

        //save
        Booking savedBooking = bookingRepository.saveBooking(booking);

        //to dto
        return bookingDtoMapper.toDto(savedBooking);
    }

    @Transactional
    @Override
    public BookingConfirmationDTO getBookingConfirmation(Long bookingId) {
        Booking booking = bookingRepository.findBookingById(bookingId);
        if (booking.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found");
        }

        Event event = eventRepository.findEventById(booking.getEventId());
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        return bookingConfirmationDtoMapper.toDto(booking, event);
    }

    @Transactional
    @Override
    public BookingDTO findBookingById(Long bookingId) {
        Booking booking = bookingRepository.findBookingById(bookingId);
        if (booking.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found");
        }
        return bookingDtoMapper.toDto(booking);
    }

    @Transactional
    @Override
    public List<BookingDTO> findAll() {
        List<Booking> bookings = bookingRepository.findAllBookings();

        return bookingDtoMapper.toDtoList(bookings);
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
        bookingForm.setEventId(eventId);
        CreateBookingDTO dto = bookingFormMapper.toDto(bookingForm);
        BookingDTO savedBooking = createBooking(dto);
        return savedBooking.id();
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
