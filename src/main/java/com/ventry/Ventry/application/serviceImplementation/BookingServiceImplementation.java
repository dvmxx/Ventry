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

import com.ventry.Ventry.application.dto.payment.PaymentRequestDTO;
import com.ventry.Ventry.application.dto.payment.PaymentResponseDTO;
import com.ventry.Ventry.application.service.PaymentService;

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

    @Autowired
    private PaymentService paymentService;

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

        //create booking from dto
        Booking booking = new Booking(
                dto.eventId(),
                new com.ventry.Ventry.domain.booking.Customer(
                        dto.customer().firstName(),
                        dto.customer().lastName(),
                        dto.customer().email(),
                        dto.customer().phone(),
                        dto.customer().address(),
                        dto.customer().city(),
                        dto.customer().state(),
                        dto.customer().zip(),
                        dto.customer().country()
                ),
                LocalDateTime.now(),
                dto.paymentMethod(),
                dto.numberOfParticipants(),
                dto.numberOfPackages(),
                participantsPrice,
                packagesPrice
        );

        //save
        Booking savedBooking = bookingRepository.saveBooking(booking);

        //calculate total price for payment
        BigDecimal totalPrice = participantsPrice.add(packagesPrice);

        //process payment
        PaymentRequestDTO paymentRequest = new PaymentRequestDTO(
                savedBooking.getId(),
                dto.paymentMethod(),
                totalPrice,
                dto.customer().email(),
                dto.customer().firstName() + " " + dto.customer().lastName());

        PaymentResponseDTO paymentResponse = paymentService.processPayment(paymentRequest);

        //check payment status
        if (paymentResponse.status() != PaymentResponseDTO.PaymentStatus.SUCCESS) {
            throw new ResponseStatusException(HttpStatus.PAYMENT_REQUIRED, paymentResponse.message() + "(Transaction: " + paymentResponse.transactionId() + ")");
        }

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
