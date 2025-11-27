package com.ventry.Ventry.application.mapper;

import com.ventry.Ventry.application.dto.booking.BookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateBookingDTO;
import com.ventry.Ventry.application.dto.booking.CreateCustomerDTO;
import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.Customer;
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
        Customer customer = new Customer(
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
        customer.setCustomerNumber("CUST-2025-001");

        testBooking = new Booking(
                10L,
                customer,
                LocalDateTime.of(2025, 11, 25, 10, 30),
                "Visa",
                3,
                2,
                new BigDecimal("300.00"),
                new BigDecimal("50")
        );
        testBooking.setId(200L);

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

        createBookingDTO = new CreateBookingDTO(
                10L,
                customerDTO,
                "Visa",
                3,
                2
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
        assertEquals(3, result.numberOfParticipants());
        assertEquals(2, result.numberOfPackages());
        assertEquals(new BigDecimal("300.00"), result.participantsPrice());
        assertEquals(new BigDecimal("50"), result.packagesPrice());

        //Verify calc totalPrice
        assertEquals(new BigDecimal("350.00"), result.totalPrice());

        //Verify customer mapping
        assertNotNull(result.customer());
        assertEquals("Adrian", result.customer().firstName());
        assertEquals("CUST-2025-001", result.customer().customerNumber());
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

        assertEquals(10L, result.getEventId());
        assertEquals("Visa", result.getPaymentMethod());
        assertEquals(3, result.getNumberOfParticipants());
        assertEquals(2, result.getNumberOfPackages());

        //Verify customer mapping
        assertNotNull(result.getCustomer());
        assertEquals("Adrian", result.getCustomer().getFirstName());
        assertEquals("adrian.essig@students.fhv.at", result.getCustomer().getEmail());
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
