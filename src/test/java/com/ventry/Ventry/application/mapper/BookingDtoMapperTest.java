package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.application.dto.booking.CreateParticipantDTO;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.customer.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

//Test DTO-to-Domain mapping; MapStruct
@SpringBootTest
public class BookingDtoMapperTest {
    @Autowired
    private BookingDtoMapper bookingDtoMapper;
    private Booking testBooking;
    private CreateBookingDTO createBookingDTO;

    @BeforeEach
    void init() {
        //Given
        CustomerId customerId = new CustomerId(1L);

        testBooking = new Booking(
                new EventId(10L),
                customerId,
                LocalDateTime.of(2025, 11, 25, 10, 30),
                "Visa",
                new BigDecimal("300.00"),
                new BigDecimal("50")
        );
        testBooking.setId(new BookingId(200L));

        CreateCustomerDTO customerDTO = new CreateCustomerDTO(
                "Adrian",
                "Essig",
                "adrian.essig@students.fhv.at",
                "+43123456789",
                "Hochschulstraße 1",
                "Dornbirn",
                "Vorarlberg",
                "6850",
                "Österreich"
        );

        CreateParticipantDTO participant1 = new CreateParticipantDTO(
                "John",
                "Doe",
                List.of(1L, 2L)
        );

        CreateParticipantDTO participant2 = new CreateParticipantDTO(
                "Jane",
                "Doe",
                List.of(3L)
        );

        createBookingDTO = new CreateBookingDTO(
                10L,
                customerDTO,
                "Visa",
                List.of(participant1, participant2),
                List.of(1L, 2L, 3L)
        );
    }

    @Test
    void toDto_Success() {
        //Given in @BeforeEach

        //When
        BookingDTO result = bookingDtoMapper.toDto(testBooking);

        //Then
        assertNotNull(result);
        assertEquals(200L, result.id());
        assertEquals(10L, result.eventId());
        assertEquals("Visa", result.paymentMethod());
        assertEquals(0, result.numberOfParticipants());
        assertEquals(new BigDecimal("300.00"), result.participantsPrice());
        assertEquals(new BigDecimal("50"), result.packagesPrice());

        //Verify calc totalPrice
        assertEquals(new BigDecimal("350.00"), result.totalPrice());

        //Customer mapping is ignored in mapper
        assertNull(result.customer());
    }

    @Test
    void toDomain_Success() {
        //Given in @BeforeEach

        //When
        Booking result = bookingDtoMapper.toDomain(createBookingDTO);

        //Then
        assertNotNull(result);
        assertNull(result.getId()); //@Mapping(target = "id", ignore = true)
        assertNull(result.getBookingDate()); //@Mapping(target = "bookingDate", ignore = true)
        assertNull(result.getParticipantsPrice()); //calced in service
        assertNull(result.getPackagesPrice()); //calced in service

        assertEquals(new EventId(10L), result.getEventId());
        assertEquals("Visa", result.getPaymentMethod());
        assertEquals(2, result.getNumberOfParticipants());

        //CustomerId mapping is ignored in mapper (set by service layer)
        assertNull(result.getCustomerId());
    }

    @Test
    void toDtoList_Success() {
        //Given
        List<Booking> bookings = List.of(testBooking, testBooking);

        //When
        List<BookingDTO> result = bookingDtoMapper.toDtoList(bookings);

        //Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(200L, result.get(0).id());
        assertEquals(new BigDecimal("350.00"), result.get(0).totalPrice());
    }

    @Test
    void toDtoList_EmptyList() {
        //Given
        List<Booking> emptyList = List.of();

        //When
        List<BookingDTO> result = bookingDtoMapper.toDtoList(emptyList);

        //Then
        assertNotNull(result);
        assertEquals(0, result.size());
    }
}
