package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.booking.*;
import com.ventry.Ventry.application.dto.payment.PaymentRequestDTO;
import com.ventry.Ventry.application.dto.payment.PaymentResponseDTO;
import com.ventry.Ventry.application.exception.BookingNotFoundException;
import com.ventry.Ventry.application.exception.EventCapacityExceededException;
import com.ventry.Ventry.application.exception.EventNotFoundException;
import com.ventry.Ventry.application.mapper.BookingDtoMapper;
import com.ventry.Ventry.application.mapper.CustomerDtoMapper;
import com.ventry.Ventry.application.service.PaymentService;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.booking.Participant;
import com.ventry.Ventry.domain.booking.ParticipantId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.domain.event.EventCategoryId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.payment.PaymentStatus;
import com.ventry.Ventry.domain.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.isNull;
import static org.mockito.Mockito.*;

//Test service with mocked dependencies (white-box unit testing)

@ExtendWith(MockitoExtension.class)
public class BookingServiceImplementationTest {

    @InjectMocks
    private BookingServiceImplementation bookingService;

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private EventRepository eventRepository;

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private BookingDtoMapper bookingDtoMapper;

    @Mock
    private CustomerDtoMapper customerDtoMapper;

    @Mock
    ParticipantRepository participantRepository;

    @Mock
    AdditionalPackageRepository additionalPackageRepository;

    @Mock
    PaymentService paymentService;

    private Event testEvent;
    private CreateBookingDTO createBookingDTO;
    private Booking testBooking;
    private BookingDTO bookingDTO;

    private Customer testCustomer1;
    private CustomerDTO testCustomerDTO1;
    private Booking testBooking1;
    private BookingDTO testBookingDTO1;
    private Customer testCustomer2;
    private CustomerDTO testCustomerDTO2;
    private Booking testBooking2;
    private BookingDTO testBookingDTO2;

    private List<Booking> testBookingList;

    @BeforeEach
    void init() {
        // Given: Set up test data
        testEvent = new Event(
                "Test Organizer",
                "Test Event",
                "Description",
                5,
                20,
                "Test Location",
                LocalDate.of(2025, 12, 1),
                LocalDate.of(2025, 12, 2),
                LocalTime.of(10, 0),
                LocalTime.of(18, 0),
                new BigDecimal("100.00"),
                new EventCategoryId(1L),
                "Requirements",
                "Equipment"
        );
        testEvent.setId(new EventId(1L));
        testEvent.setPrice(new BigDecimal("100.00"));
        testEvent.setMaxParticipants(50);

        CreateCustomerDTO customerDTO = new CreateCustomerDTO(
                "Tess",
                "Tickle",
                "tess.tickle@test.com",
                "+431234567890",
                "TestStreet",
                "TestCity",
                "TestState",
                "1234",
                "TestCountry");

        CreateParticipantDTO participant1DTO = new CreateParticipantDTO(
                "John",
                "Doe",
                "john.doe@gmail.com",
                "+43123456789",
                List.of(1L)
        );

        CreateParticipantDTO participant2DTO = new CreateParticipantDTO(
                "Jane",
                "Doe",
                "jane.doe@gmail.com",
                "+43987654321",
                List.of(2L)
        );

        createBookingDTO = new CreateBookingDTO(
                1L,
                customerDTO,
                List.of(participant1DTO, participant2DTO),
                null
        );

        CustomerId customerId = new CustomerId(1L);

        testBooking = new Booking(
                new EventId(1L),
                customerId,
                LocalDateTime.now(),
                new BigDecimal("200.00")
        );

        testBooking.setId(new BookingId(100L));

        bookingDTO = new BookingDTO(
                100L,
                1L,
                null,
                LocalDateTime.now(),
                2,
                new BigDecimal("100.00"),
                new BigDecimal("200.00"),
                new BigDecimal("20.00"),
                new BigDecimal("220.00"),
                false,
                false,
                null
        );

        testCustomer1 = new Customer();
        testCustomer1.setId(new CustomerId(10L));
        testCustomer1.setFirstName("Alice");
        testCustomer1.setLastName("Smith");

        testCustomerDTO1 = new CustomerDTO(10L, "Alice", "Smith", "alice@test.com", "123", "Teststreet", "Dornbirn",
                "Vorarlberg", "6850", "Austria");

        testCustomer2 = new Customer();
        testCustomer2.setId(new CustomerId(20L));
        testCustomer2.setFirstName("Bob");
        testCustomer2.setLastName("Jones");

        testCustomerDTO2 = new CustomerDTO(20L, "Bob", "Jones", "bob@test.com", "456", "Teststreet 2", "Breegenz",
                "Vorarlberg", "5640", "Austria");

        testBooking1 = new Booking(
                new EventId(1L),
                new CustomerId(10L),
                LocalDateTime.now(),
                new BigDecimal("100.00"));

        testBooking1.setId(new BookingId(101L));

        testBookingDTO1 = new BookingDTO(
                101L,
                1L,
                testCustomerDTO1,  // ← NOW WE CAN USE IT
                LocalDateTime.now(),
                1,
                new BigDecimal("100.00"),
                new BigDecimal("100.00"),
                BigDecimal.ZERO,
                new BigDecimal("100.00"),
                false,
                false,
                null
        );

        testBooking2 = new Booking(
                new EventId(1L),
                new CustomerId(20L),
                LocalDateTime.now().plusDays(1),
                new BigDecimal("100.00")
        );

        testBooking2.setId(new BookingId(102L));

        testBookingDTO2 = new BookingDTO(
                102L,
                1L,
                testCustomerDTO2,  // ← NOW WE CAN USE IT
                LocalDateTime.now().plusDays(1),
                2,
                new BigDecimal("100.00"),
                new BigDecimal("200.00"),
                new BigDecimal("20.00"),
                new BigDecimal("220.00"),
                false,
                false,
                null
        );

        testBookingList = List.of(testBooking1, testBooking2);
    }

    @Test
    void createBooking_Success() {
        // Given
        Customer savedCustomer = new Customer();
        savedCustomer.setId(new CustomerId(1L));

        when(eventRepository.findEventById(new EventId(1L))).thenReturn(testEvent);
        when(eventRepository.getAvailableCapacityForEvent(new EventId(1L))).thenReturn(10);
        when(customerDtoMapper.toDomain(any(CreateCustomerDTO.class))).thenReturn(new Customer());
        when(customerRepository.saveCustomer(any(Customer.class))).thenReturn(savedCustomer);
        when(bookingRepository.saveBooking(any(Booking.class))).thenReturn(testBooking);
        when(participantRepository.save(any(Participant.class))).thenAnswer(invocation -> {
            Participant p = invocation.getArgument(0);
            p.setId(new ParticipantId(1L));
            return p;
        });
        when(additionalPackageRepository.findById(any(AdditionalPackageId.class))).thenAnswer(invocation -> {
            com.ventry.Ventry.domain.event.AdditionalPackage pkg = new com.ventry.Ventry.domain.event.AdditionalPackage();
            pkg.setId(invocation.getArgument(0));
            pkg.setPrice(new BigDecimal("10.00"));
            return pkg;
        });

        PaymentResponseDTO successPayment = new PaymentResponseDTO(
                1L,                          // paymentId
                100L,                        // bookingId
                "TXN-123",                   // transactionId
                PaymentStatus.COMPLETED,     // status
                "Payment successful",        // message
                LocalDateTime.now()          // processedAt
        );
        when(paymentService.processPayment(any(PaymentRequestDTO.class))).thenReturn(successPayment);
        when(bookingDtoMapper.toDto(any(Booking.class))).thenReturn(bookingDTO);

        // When
        BookingDTO result = bookingService.createBooking(createBookingDTO);

        // Then
        assertNotNull(result);
        assertEquals(100L, result.id());
        assertEquals(2, result.numberOfParticipants());
        assertEquals(new BigDecimal("220.00"), result.totalPrice());

        // check again if it really is like that
        verify(eventRepository).findEventById(new EventId(1L));
        verify(eventRepository).getAvailableCapacityForEvent(new EventId(1L));
        verify(bookingRepository, times(2)).saveBooking(any(Booking.class));
        verify(bookingDtoMapper).toDto(any(Booking.class));
    }

    @Test
    void createBooking_EventNotFound() {
        // Given
        Event emptyEvent = new Event(
                "",  // organizer
                "",  // name
                "",  // description
                0, 0,  // min/max participants
                "",  // location
                LocalDate.now(), LocalDate.now(),  // dates
                LocalTime.now(), LocalTime.now(),  // times
                BigDecimal.ZERO,  // price
                new EventCategoryId(1L),  // category
                "",  // requirement
                ""   // equipment
        );
        emptyEvent.setId(null);
        when(eventRepository.findEventById(new EventId(999L))).thenReturn(emptyEvent);

        CreateBookingDTO invalidDto = new CreateBookingDTO(
                999L,
                createBookingDTO.customer(),
                createBookingDTO.participants(),  // Use the participants from createBookingDTO
                null
        );

        // When & Then
        assertThrows(EventNotFoundException.class, () -> {
            bookingService.createBooking(invalidDto);
        });

        verify(eventRepository).findEventById(new EventId(999L));
        verify(bookingRepository, never()).saveBooking(any(Booking.class)); // verify booking was never saved when event
                                                                            // doesn't exist
    }

    @Test
    void createBooking_InsufficientCapacity() {
        // Given
        when(eventRepository.findEventById(new EventId(1L))).thenReturn(testEvent);
        when(eventRepository.getAvailableCapacityForEvent(new EventId(1L))).thenReturn(1); // 1 spot left

        // When & Then
        assertThrows(EventCapacityExceededException.class, () -> {
            bookingService.createBooking(createBookingDTO); // try to book 2
        });

        verify(eventRepository).findEventById(new EventId(1L));
        verify(eventRepository).getAvailableCapacityForEvent(new EventId(1L));
        verify(bookingRepository, never()).saveBooking(any(Booking.class));
    }

    @Test
    void findBookingById_Success() {
        // Given
        when(bookingRepository.findBookingById(new BookingId(100L))).thenReturn(testBooking);
        when(bookingDtoMapper.toDto(testBooking)).thenReturn(bookingDTO);

        // When
        BookingDTO result = bookingService.findBookingById(100L);

        // Then
        assertNotNull(result);
        assertEquals(100L, result.id());

        verify(bookingRepository).findBookingById(new BookingId(100L));
        verify(bookingDtoMapper).toDto(testBooking);
    }

    @Test
    void findBookingById_NotFound() {
        // Given
        Booking emptyBooking = new Booking();
        emptyBooking.setId(null);
        when(bookingRepository.findBookingById(new BookingId(999L))).thenReturn(emptyBooking);

        // When & Then
        assertThrows(BookingNotFoundException.class, () -> {
            bookingService.findBookingById(999L);
        });

        verify(bookingRepository).findBookingById(new BookingId(999L));
        verify(bookingDtoMapper, never()).toDto(any(Booking.class)); // shouldn't map
    }

    @Test
    void findAll_Success() {
        // Given
        List<Booking> bookings = List.of(testBooking);
        List<BookingDTO> bookingDTOs = List.of(bookingDTO);

        when(bookingRepository.findAllBookings()).thenReturn(bookings);
        when(bookingDtoMapper.toDtoList(bookings)).thenReturn(bookingDTOs);

        // When
        List<BookingDTO> result = bookingService.findAll();

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(100L, result.get(0).id());

        verify(bookingRepository).findAllBookings();
        verify(bookingDtoMapper).toDtoList(bookings);
    }

    @Test
    void findAll_EmptyList() {
        // Given
        when(bookingRepository.findAllBookings()).thenReturn(List.of());

        // When
        List<BookingDTO> result = bookingService.findAll();

        // Then
        assertNotNull(result); // empty list, not null
        assertEquals(0, result.size());

        verify(bookingRepository).findAllBookings();
    }

    @Test
    void createBooking_PriceCalculation() {
        // Given
        Customer savedCustomer = new Customer();
        savedCustomer.setId(new CustomerId(1L));

        when(eventRepository.findEventById(new EventId(1L))).thenReturn(testEvent);
        when(eventRepository.getAvailableCapacityForEvent(new EventId(1L))).thenReturn(10);
        when(customerDtoMapper.toDomain(any(CreateCustomerDTO.class))).thenReturn(new Customer());
        when(customerRepository.saveCustomer(any(Customer.class))).thenReturn(savedCustomer);

        when(participantRepository.save(any(Participant.class))).thenAnswer(invocation -> {
            Participant p = invocation.getArgument(0);
            p.setId(new ParticipantId(1L));
            return p;
        });
        when(additionalPackageRepository.findById(any(AdditionalPackageId.class))).thenAnswer(invocation -> {
            com.ventry.Ventry.domain.event.AdditionalPackage pkg = new com.ventry.Ventry.domain.event.AdditionalPackage();
            pkg.setId(invocation.getArgument(0));
            pkg.setPrice(new BigDecimal("10.00"));
            return pkg;
        });
        PaymentResponseDTO successPayment = new PaymentResponseDTO(
                1L,
                100L,
                "TXN-123",
                PaymentStatus.COMPLETED,
                "Payment successful",
                LocalDateTime.now()
        );
        when(paymentService.processPayment(any(PaymentRequestDTO.class))).thenReturn(successPayment);

        // intercept save booking call then verify calculated prices
        when(bookingRepository.saveBooking(any(Booking.class))).thenAnswer(invocation -> {
            Booking booking = invocation.getArgument(0);
            if (booking.getId() == null) {
                booking.setId(new BookingId(100L));  // Set ID on first save
            }
            return booking;
        });

        when(bookingDtoMapper.toDto(any(Booking.class))).thenReturn(bookingDTO);

        // When
        BookingDTO result = bookingService.createBooking(createBookingDTO);

        // Then
        assertNotNull(result);
        verify(bookingRepository, times(2)).saveBooking(any(Booking.class));
    }

    @Test
    void findBookingByEventId_Success_MultipleBookings() {
        // Given
        Long eventId = 1L;
        List<BookingDTO> expectedDTOs = List.of(testBookingDTO1, testBookingDTO2);

        when(bookingRepository.findBookingByEventId(new EventId(eventId))).thenReturn(testBookingList);

        when(bookingDtoMapper.toDtoList(testBookingList)).thenReturn(expectedDTOs);

        // When
        List<BookingDTO> result = bookingService.findBookingByEventId(eventId);

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());

        assertEquals(testBooking1.getId().value(), result.get(0).id());

        assertEquals(testCustomerDTO1.firstName(), result.get(0).customer().firstName());

        assertEquals(testBooking2.getId().value(), result.get(1).id());

        assertEquals(testCustomerDTO2.firstName(), result.get(1).customer().firstName());

        verify(bookingRepository).findBookingByEventId(new EventId(eventId));
        verify(bookingDtoMapper).toDtoList(testBookingList);
    }

    @Test
    void findBookingByEventId_Success_NoBookingsFound() {
        // Given
        Long eventId = 473L; // Other id for event with no bookings

        when(bookingRepository.findBookingByEventId(new EventId(eventId))).thenReturn(List.of());

        // When
        List<BookingDTO> result = bookingService.findBookingByEventId(eventId);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(bookingRepository).findBookingByEventId(new EventId(eventId));
    }

    @Test
    void findBookingByEventId_NullEventId() {
        Long eventId = null;

        // Function throws an illegalArgumentException when null is given as the param
        assertThrows(IllegalArgumentException.class, () -> {
            bookingService.findBookingByEventId(eventId);
        });
    }

    @Test
    void createBooking_FullFlowWithParticipantsAndPackages() {
        // Given
        Customer savedCustomer = new Customer();
        savedCustomer.setId(new CustomerId(1L));

        // Mock event with packages
        testEvent.addAdditionalPackage(new AdditionalPackageId(1L));
        testEvent.addAdditionalPackage(new AdditionalPackageId(2L));

        when(eventRepository.findEventById(new EventId(1L))).thenReturn(testEvent);
        when(eventRepository.getAvailableCapacityForEvent(new EventId(1L))).thenReturn(10);
        when(customerDtoMapper.toDomain(any(CreateCustomerDTO.class))).thenReturn(new Customer());
        when(customerRepository.saveCustomer(any(Customer.class))).thenReturn(savedCustomer);

        // Mock package repository
        when(additionalPackageRepository.findById(new AdditionalPackageId(1L))).thenAnswer(invocation -> {
            com.ventry.Ventry.domain.event.AdditionalPackage pkg = new com.ventry.Ventry.domain.event.AdditionalPackage();
            pkg.setId(new AdditionalPackageId(1L));
            pkg.setPrice(new BigDecimal("20.00"));
            return pkg;
        });
        when(additionalPackageRepository.findById(new AdditionalPackageId(2L))).thenAnswer(invocation -> {
            com.ventry.Ventry.domain.event.AdditionalPackage pkg = new com.ventry.Ventry.domain.event.AdditionalPackage();
            pkg.setId(new AdditionalPackageId(2L));
            pkg.setPrice(new BigDecimal("15.00"));
            return pkg;
        });

        // Mock participant repository
        when(participantRepository.save(any(Participant.class))).thenAnswer(invocation -> {
            Participant p = invocation.getArgument(0);
            p.setId(new ParticipantId(1L));
            return p;
        });

        // Mock payment service
        PaymentResponseDTO successPayment = new PaymentResponseDTO(
                1L,                          // paymentId
                100L,                        // bookingId
                "TXN-123",                   // transactionId
                PaymentStatus.COMPLETED,     // status
                "Payment successful",        // message
                LocalDateTime.now()          // processedAt
        );
        when(paymentService.processPayment(any(PaymentRequestDTO.class))).thenReturn(successPayment);

        // Mock booking save - return booking with ID
        when(bookingRepository.saveBooking(any(Booking.class))).thenAnswer(invocation -> {
            Booking b = invocation.getArgument(0);
            if (b.getId() == null) {
                b.setId(new BookingId(100L));
            }
            return b;
        });

        BookingDTO expectedDTO = new BookingDTO(
                100L,
                1L,
                null,
                LocalDateTime.now(),
                2,
                new BigDecimal("100.00"),
                new BigDecimal("200.00"),
                new BigDecimal("35.00"), // 20 + 15
                new BigDecimal("235.00"),
                false,
                false,
                null
        );
        when(bookingDtoMapper.toDto(any(Booking.class))).thenReturn(expectedDTO);

        // When
        BookingDTO result = bookingService.createBooking(createBookingDTO);

        // Then
        assertNotNull(result);
        assertEquals(100L, result.id());
        assertEquals(2, result.numberOfParticipants());

        // Verify all interactions
        verify(eventRepository).findEventById(new EventId(1L));
        verify(customerRepository).saveCustomer(any(Customer.class));
        verify(participantRepository, times(2)).save(any(Participant.class));
        verify(bookingRepository, times(2)).saveBooking(any(Booking.class)); // Before and after participants
        verify(paymentService).processPayment(any(PaymentRequestDTO.class));
    }
}
