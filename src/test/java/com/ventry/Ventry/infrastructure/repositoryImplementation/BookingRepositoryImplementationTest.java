package com.ventry.Ventry.infrastructure.repositoryImplementation;

//Integration test with Spring context

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.Customer;
import com.ventry.Ventry.domain.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional //Rollback after each test
public class BookingRepositoryImplementationTest {

    @Autowired
    private BookingRepository bookingRepository;

    private Booking testBooking;

    @BeforeEach
    void init() {
        //Given
        Customer customer = new Customer(
                "Luke",
                "Meeanus",
                "luke.meeanus@hotmail.com",
                "+43125478963",
                "Achstraße 3",
                "Hard",
                "Vorarlberg",
                "6971",
                "Österreich"
        );

        testBooking = new Booking(
                1L, //assumption that event with ID 1 exists
                customer,
                LocalDateTime.now(),
                "PayPal",
                2,
                1,
                new BigDecimal("150.00"),
                new BigDecimal("30.00")
        );
    }

    @Test
    void saveBooking_Success() {
        //Given in @BeforeEach

        //When
        Booking savedBooking = bookingRepository.saveBooking(testBooking);

        //Then
        assertNotNull(savedBooking);
        assertNotNull(savedBooking.getId());
        assertEquals(1L, savedBooking.getEventId());
        assertEquals("PayPal", savedBooking.getPaymentMethod());
        assertEquals(2, savedBooking.getNumberOfParticipants());

        //Customer should be saved
        assertNotNull(savedBooking.getCustomer());
        assertNotNull(savedBooking.getCustomer().getCustomerNumber());
        assertEquals("Luke", savedBooking.getCustomer().getFirstName());
    }

    @Test
    void findBookingById_Success() {
        //Given
        Booking savedBooking = bookingRepository.saveBooking(testBooking);
        Long bookingId = savedBooking.getId();

        //When
        Booking foundBooking = bookingRepository.findBookingById(bookingId);

        //Then
        assertNotNull(foundBooking);
        assertNotNull(foundBooking.getId());
        assertEquals(bookingId, foundBooking.getId());
        assertEquals("PayPal", foundBooking.getPaymentMethod());
        assertFalse(foundBooking.isEmpty());
    }

    @Test
    void findBookingById_NotFound() {
        //Given
        Long nonExistentId = 999999L;

        //When
        Booking result = bookingRepository.findBookingById(nonExistentId);

        //Then
        assertNotNull(result);
        assertNull(result.getId()); //empty booking has null ID
        //cant call isEmpty() bc nullpointerex
        assertNull(result.getCustomer()); //Customer is null in empty booking
    }

    @Test
    void findAllBookings_Success() {
        //Given
        bookingRepository.saveBooking(testBooking);

        Customer customer2 = new Customer(
                "Ben",
                "Upinya",
                "ben.upinya@students.fhv.at",
                "+43660123457896",
                "Sparstraße 332",
                "Bregenz",
                "Vorarlberg",
                "6900",
                "Österreich"
        );

        Booking booking2 = new Booking(
                1L,
                customer2,
                LocalDateTime.now(),
                "Mastercard",
                3,
                0,
                new BigDecimal("225.00"),
                BigDecimal.ZERO
        );
        bookingRepository.saveBooking(booking2);

        //When
        List<Booking> bookings = bookingRepository.findAllBookings();

        //Then
        assertNotNull(bookings);
        assertTrue(bookings.size() >= 2); //At least the 2 test bookings
    }

    @Test
    void saveBooking_CustomerNumberGenerated() {
        //Given in @BeforeEach

        //When
        Booking savedBooking = bookingRepository.saveBooking(testBooking);

        //Then
        assertNotNull(savedBooking.getCustomer().getCustomerNumber());
        //Customer number should follow pattern (check if not empty)
        assertFalse(savedBooking.getCustomer().getCustomerNumber().isEmpty());
    }
}
