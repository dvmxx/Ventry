package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.mapper.BookingDtoMapper;
import com.ventry.Ventry.application.service.BookingService;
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
}
