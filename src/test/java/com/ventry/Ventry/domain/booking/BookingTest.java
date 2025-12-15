package com.ventry.Ventry.domain.booking;


//Testing Booking domain model (business logic, getters/setters)

import com.ventry.Ventry.domain.booking.BookingId;
import com.ventry.Ventry.domain.customer.CustomerId;
import com.ventry.Ventry.domain.event.AdditionalPackageId;
import com.ventry.Ventry.domain.event.EventId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
                new BigDecimal("400.00")
        );
    }

    @Test
    void createBooking_WithConstructor() {
        //Given in @BeforeEach

        //Then
        assertNotNull(booking);
        assertEquals(new EventId(5L), booking.getEventId());
        assertEquals(customerId, booking.getCustomerId());
        assertEquals(new BigDecimal("400.00"), booking.getBookingPrice());
    }

    @Test
    void addParticipant_Success() {
        //Given in @BeforeEach
        ParticipantId participantId = new ParticipantId(1L);

        //When
        booking.addParticipant(participantId);

        //Then
        assertEquals(1, booking.getNumberOfParticipants());
        assertTrue(booking.getParticipants().contains(participantId));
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
    void createBooking_WithDefaultConstructor() {
        //Given & When
        Booking emptyBooking = new Booking();

        //Then
        assertNotNull(emptyBooking);
        assertNull(emptyBooking.getId());
        assertNull(emptyBooking.getEventId());
        assertNull(emptyBooking.getCustomerId());
    }

    @Test
    void calculatePrice_WithMultipleParticipantsAndPackages() {
        //Given
        Participant participant1 = new Participant("John", "Doe", "john@test.com", "+43111");
        participant1.bookPackage(new AdditionalPackageId(1L), new BigDecimal("20.00"));
        participant1.bookPackage(new AdditionalPackageId(2L), new BigDecimal("15.00"));

        Participant participant2 = new Participant("Jane", "Doe", "jane@test.com", "+43222");
        participant2.bookPackage(new AdditionalPackageId(3L), new BigDecimal("10.00"));

        List<Participant> participants = List.of(participant1, participant2);

        //When
        Booking.BookingPriceDetails priceDetails = booking.calculatePrice(participants);

        //Then
        // bookingPrice is 400.00 per participant, so 2 * 400.00 = 800.00
        assertEquals(new BigDecimal("800.00"), priceDetails.participantsPrice());
        // packages: 20 + 15 + 10 = 45.00
        assertEquals(new BigDecimal("45.00"), priceDetails.packagesPrice());
        // total: 800 + 45 = 845.00
        assertEquals(new BigDecimal("845.00"), priceDetails.totalPrice());
    }

    @Test
    void calculatePrice_WithNoPackages() {
        //Given
        Participant participant1 = new Participant("John", "Doe", "john@test.com", "+43111");
        Participant participant2 = new Participant("Jane", "Doe", "jane@test.com", "+43222");
        List<Participant> participants = List.of(participant1, participant2);

        //When
        Booking.BookingPriceDetails priceDetails = booking.calculatePrice(participants);

        //Then
        assertEquals(new BigDecimal("800.00"), priceDetails.participantsPrice());
        assertEquals(BigDecimal.ZERO, priceDetails.packagesPrice());
        assertEquals(new BigDecimal("800.00"), priceDetails.totalPrice());
    }

    @Test
    void calculatePrice_EmptyParticipantList() {
        //Given
        List<Participant> emptyList = List.of();

        //When
        Booking.BookingPriceDetails priceDetails = booking.calculatePrice(emptyList);

        //Then
        assertEquals(new BigDecimal("0.00"), priceDetails.participantsPrice());
        assertEquals(BigDecimal.ZERO, priceDetails.packagesPrice());
        assertEquals(new BigDecimal("0.00"), priceDetails.totalPrice());
    }

    @Test
    void checkInParticipant_Success() {
        //Given
        ParticipantId participantId = new ParticipantId(1L);
        booking.addParticipant(participantId);

        Participant participant = new Participant("John", "Doe", "john@test.com", "+43111");
        participant.setId(participantId);

        //When
        booking.checkInParticipant(participant);

        //Then
        assertNotNull(participant.getCheckedInAt());
    }

    @Test
    void checkInParticipant_NotInBooking_ThrowsException() {
        //Given
        Participant participant = new Participant("John", "Doe", "john@test.com", "+43111");
        participant.setId(new ParticipantId(999L)); // Not in booking

        //When & Then
        assertThrows(IllegalArgumentException.class, () -> {
            booking.checkInParticipant(participant);
        });
    }

    @Test
    void checkOutParticipant_Success() {
        //Given
        ParticipantId participantId = new ParticipantId(1L);
        booking.addParticipant(participantId);

        Participant participant = new Participant("John", "Doe", "john@test.com", "+43111");
        participant.setId(participantId);
        participant.checkIn();

        //When
        booking.checkOutParticipant(participant);

        //Then
        assertNotNull(participant.getCheckedOutAt());
    }

    @Test
    void checkOutParticipant_NotInBooking_ThrowsException() {
        //Given
        Participant participant = new Participant("John", "Doe", "john@test.com", "+43111");
        participant.setId(new ParticipantId(999L)); // Not in booking
        participant.checkIn();

        //When & Then
        assertThrows(IllegalArgumentException.class, () -> {
            booking.checkOutParticipant(participant);
        });
    }

    @Test
    void removeParticipant_Success() {
        //Given
        ParticipantId participantId = new ParticipantId(1L);
        booking.addParticipant(participantId);

        //When
        booking.removeParticipant(participantId);

        //Then
        assertEquals(0, booking.getNumberOfParticipants());
        assertFalse(booking.getParticipants().contains(participantId));
    }

    @Test
    void getParticipants_ReturnsImmutableCopy() {
        //Given
        ParticipantId participantId = new ParticipantId(1L);
        booking.addParticipant(participantId);

        //When
        List<ParticipantId> participants = booking.getParticipants();

        //Then
        assertThrows(UnsupportedOperationException.class, () -> {
            participants.add(new ParticipantId(2L));
        });
    }
}
