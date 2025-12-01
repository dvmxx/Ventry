package com.ventry.Ventry.domain.booking;


//Testing Booking domain model (business logic, getters/setters)

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class BookingTest {
    private Booking booking;
    private CustomerId customerId;

    @BeforeEach
    void init() {
        //Given
        customerId = new CustomerId(1L);

        booking = new Booking(
                new EventId(5L),
                customerId,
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
        assertEquals(new EventId(5L), booking.getEventId());
        assertEquals(customerId, booking.getCustomerId());
        assertEquals("Mastercard", booking.getPaymentMethod());
        assertEquals(4, booking.getNumberOfParticipants());
        assertEquals(3, booking.getNumberOfPackages());
        assertEquals(new BigDecimal("400.00"), booking.getParticipantsPrice());
        assertEquals(new BigDecimal("75.00"), booking.getPackagesPrice());
    }

    @Test
    void isEmpty_WithValidCustomerId() {
        //Given in @BeforeEach

        //When
        boolean result = booking.isEmpty();

        //Then
        assertFalse(result);
    }

    @Test
    void isEmpty_WithNullCustomerId() {
        //Given
        Booking emptyBooking = new Booking();

        //When
        boolean result = emptyBooking.isEmpty();

        //Then
        assertTrue(result);
    }

    @Test
    void setId_Success() {
        //Given in @BeforeEach

        //When
        booking.setId(new BookingId(999L));

        //Then
        assertEquals(new BookingId(999L), booking.getId());
    }

    @Test
    void setEventId_Success() {
        //Given in @BeforeEach

        //When
        booking.setEventId(new EventId(42L));

        //Then
        assertEquals(new EventId(42L), booking.getEventId());
    }

    @Test
    void setCustomerId_Success() {
        //Given
        CustomerId newCustomerId = new CustomerId(42L);

        //When
        booking.setCustomerId(newCustomerId);

        //Then
        assertEquals(newCustomerId, booking.getCustomerId());
        assertEquals(42L, booking.getCustomerId().value());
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
        assertNull(emptyBooking.getCustomerId());
    }
}
