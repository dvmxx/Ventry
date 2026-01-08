package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.booking.*;
import com.ventry.Ventry.application.dto.invoice.InvoiceDTO;
import com.ventry.Ventry.application.dto.payment.PaymentRequestDTO;
import com.ventry.Ventry.application.dto.payment.PaymentResponseDTO;
import com.ventry.Ventry.application.exception.BookingNotFoundException;
import com.ventry.Ventry.application.exception.CustomerNotFoundException;
import com.ventry.Ventry.application.exception.EventCapacityExceededException;
import com.ventry.Ventry.application.exception.EventNotFoundException;
import com.ventry.Ventry.application.exception.ParticipantNotFoundException;
import com.ventry.Ventry.application.exception.PaymentFailedException;
import com.ventry.Ventry.application.mapper.*;
import com.ventry.Ventry.application.service.BookingService;
import com.ventry.Ventry.application.service.InvoiceService;
import com.ventry.Ventry.application.service.PaymentService;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.booking.ParticipantId;
import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.hiking.PathDifficulty;
import com.ventry.Ventry.domain.repository.AdditionalPackageRepository;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.CustomerRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.domain.repository.ParticipantRepository;
import com.ventry.Ventry.presentation.ui.form.BookingForm;
import com.ventry.Ventry.presentation.ui.mapper.BookingFormMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ventry.Ventry.domain.payment.PaymentStatus;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingServiceImplementation implements BookingService {

    private static final Logger logger = LoggerFactory.getLogger(BookingServiceImplementation.class);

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

    @Autowired
    private ParticipantRepository participantRepository;

    @Autowired
    private AdditionalPackageRepository additionalPackageRepository;

    @Autowired
    private InvoiceService invoiceService;

    @Transactional
    @Override
    public BookingDTO createBooking(CreateBookingDTO dto) {
        logger.info("=== START createBooking ===");
        logger.info("DTO eventId: {}", dto.eventId());
        logger.info("DTO customer: {}", dto.customer());
        logger.info("DTO participants size: {}", dto.participants() != null ? dto.participants().size() : "null");

        logger.info("About to call eventRepository.findEventById...");
        Event event = eventRepository.findEventById(new EventId(dto.eventId()));
        logger.info("Event found: {}", event.getId());
        if (event == null || event.getId() == null) {
            throw new EventNotFoundException(dto.eventId());
        }

        // check cap
        logger.info("Checking capacity...");
        int numberOfParticipants = dto.participants().size();
        logger.info("Number of participants: {}", numberOfParticipants);
        logger.info("About to call getAvailableCapacityForEvent...");
        int availableCapacity = eventRepository.getAvailableCapacityForEvent(new EventId(dto.eventId()));
        logger.info("Available capacity: {}", availableCapacity);
        if (availableCapacity - numberOfParticipants < 0) {
            throw new EventCapacityExceededException(dto.eventId());
        }
        logger.info("Capacity check passed");

        // Save customer first to get ID
        logger.info("About to convert customer DTO to domain...");
        Customer customer = customerDtoMapper.toDomain(dto.customer());
        logger.info("Customer domain object created");
        logger.info("About to call customerRepository.saveCustomer...");
        Customer savedCustomer = customerRepository.saveCustomer(customer);
        logger.info("Customer saved with ID: {}", savedCustomer.getId().value());

        // create booking
        Booking booking = new Booking(
                new EventId(dto.eventId()),
                savedCustomer.getId(),
                LocalDateTime.now(),
                event.getPrice());

        if (dto.selectedPathDifficulty() != null && !dto.selectedPathDifficulty().isBlank()) {
            booking.setSelectedPathDifficulty(PathDifficulty.valueOf(dto.selectedPathDifficulty()));
        }

        logger.info("Booking created with customerId: {}", booking.getCustomerId().value());

        // save booking
        logger.info("Calling first saveBooking...");
        Booking savedBooking = bookingRepository.saveBooking(booking);
        logger.info("First save returned - Booking ID: {}, CustomerId: {}",
                savedBooking.getId() != null ? savedBooking.getId().value() : "null",
                savedBooking.getCustomerId() != null ? savedBooking.getCustomerId().value() : "NULL");

        // Create participants
        List<Participant> participants = new java.util.ArrayList<>();
        for (var participantDto : dto.participants()) {
            Participant participant = new Participant(
                    participantDto.firstName(),
                    participantDto.lastName(),
                    participantDto.email(),
                    participantDto.phone());

            // Assign individual packages to participant
            if (participantDto.additionalPackageIds() != null) {
                for (Long packageId : participantDto.additionalPackageIds()) {
                    var additionalPackage = additionalPackageRepository.findById(new AdditionalPackageId(packageId));
                    if (additionalPackage.getId() != null) {
                        participant.bookPackage(
                                new AdditionalPackageId(packageId),
                                additionalPackage.getPrice());
                    }
                }
            }
            participants.add(participant);
        }

        // Calculate total price
        var priceDetails = savedBooking.calculatePrice(participants);
        var totalPrice = priceDetails.totalPrice();

        // process payment
        PaymentRequestDTO paymentRequest = new PaymentRequestDTO(
                savedBooking.getId().value(),
                "Credit Card",
                totalPrice,
                dto.customer().email(),
                dto.customer().firstName() + " " + dto.customer().lastName());

        PaymentResponseDTO paymentResponse = paymentService.processPayment(paymentRequest);

        // check payment status
        if (paymentResponse.status() != PaymentStatus.COMPLETED) {
            throw new PaymentFailedException(
                    paymentResponse.message() + "(Transaction: " + paymentResponse.transactionId() + ")");
        }

        // Save participants and add them to the booking
        for (Participant participant : participants) {
            Participant savedParticipant = participantRepository.save(participant);
            savedBooking.addParticipant(savedParticipant.getId());
        }

        // Update booking with participant IDs
        logger.info("Calling second saveBooking - CustomerId before save: {}",
                savedBooking.getCustomerId() != null ? savedBooking.getCustomerId().value() : "NULL");
        savedBooking = bookingRepository.saveBooking(savedBooking);
        logger.info("Second save completed - CustomerId: {}",
                savedBooking.getCustomerId() != null ? savedBooking.getCustomerId().value() : "NULL");

        // to dto
        logger.info("=== END createBooking ===");
        return bookingDtoMapper.toDto(savedBooking);
    }

    @Transactional
    @Override
    public BookingConfirmationDTO getBookingConfirmation(Long bookingId) {
        Booking booking = bookingRepository.findBookingById(new BookingId(bookingId));
        if (booking == null || booking.getId() == null) {
            throw new BookingNotFoundException(bookingId);
        }

        Event event = eventRepository.findEventById(booking.getEventId());
        if (event == null || event.getId() == null) {
            throw new EventNotFoundException(booking.getEventId().value());
        }

        Customer customer = customerRepository.findCustomerById(booking.getCustomerId());
        if (customer.getId() == null) {
            throw new CustomerNotFoundException(booking.getCustomerId().value());
        }

        return bookingConfirmationDtoMapper.toDto(booking, event, customer);
    }

    @Transactional
    @Override
    public BookingDTO findBookingById(Long bookingId) {
        Booking booking = bookingRepository.findBookingById(new BookingId(bookingId));
        if (booking == null || booking.getId() == null) {
            throw new BookingNotFoundException(bookingId);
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
        InvoiceDTO invoice = invoiceService.createInvoice(savedBooking);
        logger.info("New invoice created: {}", invoice);
        return savedBooking.id();
    }

    @Transactional
    public List<ParticipantDTO> findParticipantByBookingId(Long bookingId) {
        List<Participant> participants = participantRepository.findByBookingId(new BookingId(bookingId));

        // Map to DTOs
        return participants.stream()
                .map(p -> new ParticipantDTO(
                        p.getId() != null ? p.getId().value() : null,
                        p.getFirstName(),
                        p.getLastName(),
                        p.getEmail(),
                        p.getPhone(),
                        p.getCheckedInAt(),
                        p.getCheckedOutAt(),
                        p.getBookedPackages().stream()
                                .map(ap -> new BookedPackageDTO(
                                        ap.packageId().value(),
                                        ap.price()))
                                .toList()))
                .toList();
    }

    @Transactional
    public List<BookingDTO> findBookingByEventId(Long eventId) {
        List<Booking> bookings = bookingRepository.findBookingByEventId(new EventId(eventId));
        return bookingDtoMapper.toDtoList(bookings);
    }

    @Transactional
    @Override
    public void checkInParticipant(Long bookingId, Long participantId) {
        Booking booking = bookingRepository.findBookingById(new BookingId(bookingId));
        if (booking == null || booking.getId() == null) {
            throw new BookingNotFoundException(bookingId);
        }

        Participant participant = participantRepository.findById(new ParticipantId(participantId));
        if (participant == null || participant.getId() == null) {
            throw new ParticipantNotFoundException(participantId);
        }

        booking.checkInParticipant(participant);
        participantRepository.save(participant);
    }

    @Transactional
    @Override
    public void checkOutParticipant(Long bookingId, Long participantId) {
        Booking booking = bookingRepository.findBookingById(new BookingId(bookingId));
        if (booking == null || booking.getId() == null) {
            throw new BookingNotFoundException(bookingId);
        }

        Participant participant = participantRepository.findById(new ParticipantId(participantId));
        if (participant == null || participant.getId() == null) {
            throw new ParticipantNotFoundException(participantId);
        }

        booking.checkOutParticipant(participant);
        participantRepository.save(participant);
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

        List<Booking> openBookingList = bookingRepository.findNotCheckedInBookingByEventId(new EventId(eventId));
        int openBookings = openBookingList.size();
        int uncheckedParticipants = 0;

        for (Booking booking : openBookingList) {
            uncheckedParticipants += bookingRepository.countParticipantsByBookingId(booking.getId());
        }

        return new CheckInInfoDTO(bookings, closedBookings, openBookings, participants, checkedParticipants,
                uncheckedParticipants, presentParticipants);
    }

}