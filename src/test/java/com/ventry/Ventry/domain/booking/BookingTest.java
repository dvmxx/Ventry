package com.ventry.Ventry.domain.booking;


//Testing Booking domain model (business logic, getters/setters)

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class BookingTest {
    private Booking booking;
    private Customer customer;

    @BeforeEach
    void init() {
        //Given
        customer = new Customer(
                "Jenna",
                "Talia",
                "jenna.talia@fhv.at",
                "+43123456788",
                "Thaliastraße 69",
                "Bregenz",
                "Vorarlberg",
                "6900",
                "Österreich"
        );

        booking = new Booking(
                5L,
                customer,
                LocalDateTime.of(2025, 12, 1, 14, 0),
                "Mastercard",
                4,
                3,
                new BigDecimal("400.00"),
                new BigDecimal("75.00")
        );
    }

    @Test
    void createBooking_WithConstructor() {
        //Given in @BeforeEach

        //Then
        assertNotNull(booking);
        assertEquals(5L, booking.getEventId());
        assertEquals(customer, booking.getCustomer());
        assertEquals("Mastercard", booking.getPaymentMethod());
        assertEquals(4, booking.getNumberOfParticipants());
        assertEquals(3, booking.getNumberOfPackages());
        assertEquals(new BigDecimal("400.00"), booking.getParticipantsPrice());
        assertEquals(new BigDecimal("75.00"), booking.getPackagesPrice());
    }

    @Test
    void isEmpty_WithValidCustomer() {
        //Given in @BeforeEach

        //When
        boolean result = booking.isEmpty();

        //Then
        assertFalse(result);
    }

    @Test
    void isEmpty_WithEmptyCustomer() {
        //Given
        Customer emptyCustomer = new Customer();
        emptyCustomer.setFirstName(""); //empty string, not null
        Booking emptyBooking = new Booking();
        emptyBooking.setCustomer(emptyCustomer);

        //When
        boolean result = emptyBooking.isEmpty();

        //Then
        assertTrue(result);
    }

    @Test
    void setId_Success() {
        //Given in @BeforeEach

        //When
        booking.setId(999L);

        //Then
        assertEquals(999L, booking.getId());
    }

    @Test
    void setEventId_Success() {
        //Given in @BeforeEach

        //When
        booking.setEventId(42L);

        //Then
        assertEquals(42L, booking.getEventId());
    }

    @Test
    void setCustomer_Success() {
        //Given
        Customer newCustomer = new Customer(
                "Klee",
                "Torres",
                "klee.torres@gmail.com",
                "+43987654321",
                "Venusstraße 38",
                "Dornbirn",
                "Vorarlberg",
                "6850",
                "Österreich"
        );

        //When
        booking.setCustomer(newCustomer);

        //Then
        assertEquals(newCustomer, booking.getCustomer());
        assertEquals("Klee", booking.getCustomer().getFirstName());
    }

    @Test
    void setBookingDate_Success() {
        //Given
        LocalDateTime newDate = LocalDateTime.of(2025, 12, 15, 9, 30);

        //When
        booking.setBookingDate(newDate);

        //Then
        assertEquals(newDate, booking.getBookingDate());
    }

    @Test
    void setPaymentMethod_Success() {
        //Given in @BeforeEach

        //When
        booking.setPaymentMethod("American Express");

        //Then
        assertEquals("American Express", booking.getPaymentMethod());
    }

    @Test
    void setNumberOfParticipants_Success() {
        //Given in @BeforeEach

        //When
        booking.setNumberOfParticipants(3);

        //Then
        assertEquals(3, booking.getNumberOfParticipants());
    }

    @Test
    void setNumberOfPackages_Success() {
        //Given in @BeforeEach

        //When
        booking.setNumberOfPackages(5);

        //Then
        assertEquals(5, booking.getNumberOfPackages());
    }

    @Test
    void setPrices_Success() {
        //Given in @BeforeEach

        //When
        booking.setParticipantsPrice(new BigDecimal("1000.00"));
        booking.setPackagesPrice(new BigDecimal("200.00"));

        //Then
        assertEquals(new BigDecimal("1000.00"), booking.getParticipantsPrice());
        assertEquals(new BigDecimal("200.00"), booking.getPackagesPrice());
    }

    @Test
    void createBooking_WithDefaultConstructor() {
        //Given & When
        Booking emptyBooking = new Booking();

        //Then
        assertNotNull(emptyBooking);
        assertNull(emptyBooking.getId());
        assertNull(emptyBooking.getEventId());
        assertNull(emptyBooking.getCustomer());
    }
}
