package com.ventry.Ventry.domain.booking;

import com.ventry.Ventry.domain.event.AdditionalPackageId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class ParticipantTest {
    private Participant participant;

    @BeforeEach
    void init() {
        participant = new Participant(
                "John",
                "Doe",
                "john.doe@example.com",
                "+43123456789"
        );
    }

    @Test
    void createParticipant_WithConstructor() {
        //Given & When in @BeforeEach

        //Then
        assertNotNull(participant);
        assertEquals("John", participant.getFirstName());
        assertEquals("Doe", participant.getLastName());
        assertEquals("john.doe@example.com", participant.getEmail());
        assertEquals("+43123456789", participant.getPhone());
        assertNull(participant.getCheckedInAt());
        assertNull(participant.getCheckedOutAt());
    }

    @Test
    void checkIn_Success() {
        //Given in @BeforeEach

        //When
        LocalDateTime beforeCheckIn = LocalDateTime.now();
        participant.checkIn();
        LocalDateTime afterCheckIn = LocalDateTime.now();

        //Then
        assertNotNull(participant.getCheckedInAt());
        assertTrue(participant.getCheckedInAt().isAfter(beforeCheckIn.minusSeconds(1)));
        assertTrue(participant.getCheckedInAt().isBefore(afterCheckIn.plusSeconds(1)));
        assertNull(participant.getCheckedOutAt());
    }

    @Test
    void checkOut_Success() {
        //Given
        participant.checkIn();

        //When
        LocalDateTime beforeCheckOut = LocalDateTime.now();
        participant.checkOut();
        LocalDateTime afterCheckOut = LocalDateTime.now();

        //Then
        assertNotNull(participant.getCheckedOutAt());
        assertTrue(participant.getCheckedOutAt().isAfter(beforeCheckOut.minusSeconds(1)));
        assertTrue(participant.getCheckedOutAt().isBefore(afterCheckOut.plusSeconds(1)));
    }

    @Test
    void bookPackage_Success() {
        //Given in @BeforeEach
        AdditionalPackageId packageId = new AdditionalPackageId(1L);
        BigDecimal packagePrice = new BigDecimal("25.00");

        //When
        participant.bookPackage(packageId, packagePrice);

        //Then
        assertEquals(1, participant.getBookedPackages().size());
        assertEquals(packageId, participant.getBookedPackages().get(0).packageId());
        assertEquals(packagePrice, participant.getBookedPackages().get(0).price());
    }

    @Test
    void bookMultiplePackages_Success() {
        //Given
        AdditionalPackageId package1 = new AdditionalPackageId(1L);
        AdditionalPackageId package2 = new AdditionalPackageId(2L);

        //When
        participant.bookPackage(package1, new BigDecimal("25.00"));
        participant.bookPackage(package2, new BigDecimal("30.00"));

        //Then
        assertEquals(2, participant.getBookedPackages().size());
    }

    @Test
    void getBookedPackages_ReturnsImmutableCopy() {
        //Given
        participant.bookPackage(new AdditionalPackageId(1L), new BigDecimal("25.00"));

        //When
        var packages = participant.getBookedPackages();

        //Then
        assertThrows(UnsupportedOperationException.class, () -> {
            packages.add(new BookedPackage(new AdditionalPackageId(2L), BigDecimal.TEN));
        });
    }

    @Test
    void setId_Success() {
        //Given
        ParticipantId participantId = new ParticipantId(100L);

        //When
        participant.setId(participantId);

        //Then
        assertEquals(participantId, participant.getId());
    }
}