package com.ventry.Ventry.infrastructure.repositoryImplementation;

//Integration test with Spring context

import com.ventry.Ventry.domain.booking.Booking;
import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.customer.Customer;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.CustomerRepository;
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

    @Autowired
    private CustomerRepository customerRepository;

    private Booking testBooking;
    private CustomerId testCustomerId;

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

        // Save customer first to get ID
        Customer savedCustomer = customerRepository.saveCustomer(customer);
        testCustomerId = savedCustomer.getId();

        testBooking = new Booking(
                new EventId(1L), //assumption that event with ID 1 exists
                testCustomerId,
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
        assertEquals(new EventId(1L), savedBooking.getEventId());
        assertEquals("PayPal", savedBooking.getPaymentMethod());
        assertEquals(2, savedBooking.getNumberOfParticipants());

        //CustomerId should be preserved
        assertNotNull(savedBooking.getCustomerId());
        assertEquals(testCustomerId, savedBooking.getCustomerId());
    }

    @Test
    void findBookingById_Success() {
        //Given
        Booking savedBooking = bookingRepository.saveBooking(testBooking);
        BookingId bookingId = savedBooking.getId();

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
        BookingId nonExistentId = new BookingId(999999L);

        //When
        Booking result = bookingRepository.findBookingById(nonExistentId);

        //Then
        assertNotNull(result);
        assertNull(result.getId()); //empty booking has null ID
        assertTrue(result.isEmpty()); //CustomerId is null in empty booking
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
        Customer savedCustomer2 = customerRepository.saveCustomer(customer2);
        CustomerId customerId2 = savedCustomer2.getId();

        Booking booking2 = new Booking(
                new EventId(1L),
                customerId2,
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

}
