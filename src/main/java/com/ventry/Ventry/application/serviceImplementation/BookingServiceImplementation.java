package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.booking.*;
import com.ventry.Ventry.application.mapper.*;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.CustomerRepository;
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
import java.util.stream.Collectors;

@Service
public class BookingServiceImplementation implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private BookingDtoMapper bookingDtoMapper;

    @Autowired
    private CustomerDtoMapper customerDtoMapper;

    @Autowired
    private BookingConfirmationDtoMapper bookingConfirmationDtoMapper;

    @Autowired
    private CheckInDtoMapper checkInDtoMapper;

    @Autowired
    private ParticipantDtoMapper participantDtoMapper;

    @Autowired
    private BookingFormMapper bookingFormMapper;

    @Autowired
    private PaymentService paymentService;

    @Transactional
    @Override
    public BookingDTO createBooking(CreateBookingDTO dto) {
        Event event = eventRepository.findEventById(new EventId(dto.eventId()));
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        // check cap
        int availableCapacity = eventRepository.getAvailableCapacityForEvent(new EventId(dto.eventId()));
        if (availableCapacity - dto.numberOfParticipants() < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Not enough capacity for event: " + availableCapacity);
        }

        // calc price
        BigDecimal participantsPrice = event.getPrice().multiply(new BigDecimal(dto.numberOfParticipants()));
        BigDecimal packagesPrice = event.getAdditionalPackagePrice().multiply(new BigDecimal(dto.numberOfPackages()));

        // Save customer first to get ID
        Customer customer = customerDtoMapper.toDomain(dto.customer());
        Customer savedCustomer = customerRepository.saveCustomer(customer);

        // create booking from dto
        Booking booking = new Booking(
                new EventId(dto.eventId()),
                savedCustomer.getId(),
                LocalDateTime.now(),
                dto.paymentMethod(),
                dto.numberOfParticipants(),
                dto.numberOfPackages(),
                participantsPrice,
                packagesPrice);

        // save
        Booking savedBooking = bookingRepository.saveBooking(booking);

        // calculate total price for payment
        List<Participant> participantList = new ArrayList<Participant>();

        for (int counter = 1; counter <= savedBooking.getNumberOfParticipants(); ++counter) {
            Participant participant = new Participant(
                    savedBooking.getId(),
                    ("P" + counter),
                    (""),
                    false,
                    false
            );

            participantList.add(participant);
        }

        bookingRepository.saveParticipants(participantList);
        //calculate total price for payment
        BigDecimal totalPrice = participantsPrice.add(packagesPrice);

        // process payment
        PaymentRequestDTO paymentRequest = new PaymentRequestDTO(
                savedBooking.getId().value(),
                dto.paymentMethod(),
                totalPrice,
                dto.customer().email(),
                dto.customer().firstName() + " " + dto.customer().lastName());

        PaymentResponseDTO paymentResponse = paymentService.processPayment(paymentRequest);

        // check payment status
        if (paymentResponse.status() != PaymentResponseDTO.PaymentStatus.SUCCESS) {
            throw new ResponseStatusException(HttpStatus.PAYMENT_REQUIRED,
                    paymentResponse.message() + "(Transaction: " + paymentResponse.transactionId() + ")");
        }

        // to dto
        return bookingDtoMapper.toDto(savedBooking);
    }

    @Transactional
    @Override
    public BookingConfirmationDTO getBookingConfirmation(Long bookingId) {
        Booking booking = bookingRepository.findBookingById(new BookingId(bookingId));
        if (booking.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found");
        }

        Event event = eventRepository.findEventById(booking.getEventId());
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        Customer customer = customerRepository.findCustomerById(booking.getCustomerId());
        if (customer.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found");
        }

        return bookingConfirmationDtoMapper.toDto(booking, event, customer);
    }

    @Transactional
    @Override
    public BookingDTO findBookingById(Long bookingId) {
        Booking booking = bookingRepository.findBookingById(new BookingId(bookingId));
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
           List<Participant> participantList = bookingRepository.findParticipantByBookingId(new BookingId(bookingId));

        return participantDtoMapper.toDtoList(participantList);
    }

    @Transactional
    public List<BookingDTO> findBookingByEventId(Long eventId) {

        List<Booking> bookings = bookingRepository.findBookingByEventId(new EventId(eventId));

        return bookings.stream().map(booking -> {
            BookingDTO dto = bookingDtoMapper.toDto(booking);
            Customer customer = customerRepository.findCustomerById(booking.getCustomerId());
            CustomerDTO customerDTO = customerDtoMapper.toDto(customer);
            return new BookingDTO(
                    dto.id(),
                    dto.eventId(),
                    customerDTO,
                    dto.bookingDate(),
                    dto.paymentMethod(),
                    dto.numberOfParticipants(),
                    dto.numberOfPackages(),
                    dto.participantsPrice(),
                    dto.packagesPrice(),
                    dto.totalPrice(),
                    dto.checkedIn(),
                    dto.checkedOut()
            );
        })
                .collect(Collectors.toList());
    }


    @Transactional
    public List<CheckInBookingDTO> findCheckInBookingByEventId(Long eventId) {

        return checkInDtoMapper.toDtoList(bookingRepository.findBookingByEventId(new EventId(eventId)));
    }

    @Transactional
    @Override
    public CheckInInfoDTO summarizeCheckInState(Long eventId) {

        List<Booking> bookingList = bookingRepository.findBookingByEventId(new EventId(eventId));
        int bookings = bookingList.size();
        int participants = 0;

        for (Booking booking : bookingList) {
            participants += bookingRepository.countParticipantsByBookingId(booking.getId());
        }

        List<Booking> closedBookingList = bookingRepository.findCheckedInBookingByEventId(new EventId(eventId));
        int closedBookings = closedBookingList.size();
        int checkedParticipants = 0;
        int presentParticipants = 0;

        for (Booking booking : closedBookingList) {
            checkedParticipants += bookingRepository.countParticipantsByBookingId(booking.getId());
            presentParticipants += bookingRepository.countPresentParticipantsByBookingId(booking.getId());
        }


        List <Booking> openBookingList = bookingRepository.findNotCheckedInBookingByEventId(new EventId(eventId));
        int openBookings = openBookingList.size();
        int uncheckedParticipants = 0;

        for (Booking booking : openBookingList) {
            uncheckedParticipants += bookingRepository.countParticipantsByBookingId(booking.getId());
        }

        return new CheckInInfoDTO(bookings, closedBookings, openBookings, participants, checkedParticipants,
                uncheckedParticipants, presentParticipants);
    }

}