package com.ventry.Ventry.domain.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

public class EventTest {
    private Event event;

    @BeforeEach
    void init() {
        event = new Event(
                "Test Organizer",
                "Test Event",
                "Test Description",
                5,
                20,
                "Test Location",
                LocalDate.of(2025, 12, 1),
                LocalDate.of(2025, 12, 2),
                LocalTime.of(10, 0),
                LocalTime.of(18, 0),
                new BigDecimal("100.00"),
                new EventCategoryId(1L),
                "Test Requirements",
                "Test Equipment"
        );
    }

    @Test
    void createEvent_WithConstructor() {
        //Given & When in @BeforeEach

        //Then
        assertNotNull(event);
        assertEquals("Test Organizer", event.getOrganizer());
        assertEquals("Test Event", event.getName());
        assertEquals("Test Description", event.getDescription());
        assertEquals(5, event.getMinParticipants());
        assertEquals(20, event.getMaxParticipants());
        assertEquals("Test Location", event.getLocation());
        assertEquals(new BigDecimal("100.00"), event.getPrice());
        assertNotNull(event.getAdditionalPackages());
        assertEquals(0, event.getAdditionalPackages().size());
    }

    @Test
    void addAdditionalPackage_Success() {
        //Given in @BeforeEach
        AdditionalPackageId packageId = new AdditionalPackageId(1L);

        //When
        event.addAdditionalPackage(packageId);

        //Then
        assertEquals(1, event.getAdditionalPackages().size());
        assertTrue(event.getAdditionalPackages().contains(packageId));
    }

    @Test
    void removeAdditionalPackage_Success() {
        //Given
        AdditionalPackageId packageId = new AdditionalPackageId(1L);
        event.addAdditionalPackage(packageId);

        //When
        event.removeAdditionalPackage(packageId);

        //Then
        assertEquals(0, event.getAdditionalPackages().size());
        assertFalse(event.getAdditionalPackages().contains(packageId));
    }

    @Test
    void getAdditionalPackages_ReturnsImmutableCopy() {
        //Given
        event.addAdditionalPackage(new AdditionalPackageId(1L));

        //When
        var packages = event.getAdditionalPackages();

        //Then
        assertThrows(UnsupportedOperationException.class, () -> {
            packages.add(new AdditionalPackageId(2L));
        });
    }

    @Test
    void calculateEventDuration_MultiDay() {
        //Given - event from BeforeEach spans from Dec 1 10:00 to Dec 2 18:00

        //When
        String duration = event.calculateEventDuration();

        //Then
        assertEquals("1 day, 8 hours", duration);
    }

    @Test
    void calculateEventDuration_SameDay() {
        //Given
        Event singleDayEvent = new Event(
                "Organizer",
                "Event",
                "Description",
                5, 20,
                "Location",
                LocalDate.of(2025, 12, 1),
                LocalDate.of(2025, 12, 1),
                LocalTime.of(10, 0),
                LocalTime.of(15, 30),
                new BigDecimal("100.00"),
                new EventCategoryId(1L),
                "Requirements",
                "Equipment"
        );

        //When
        String duration = singleDayEvent.calculateEventDuration();

        //Then
        assertEquals("5 hours, 30 minutes", duration);
    }

    @Test
    void calculateEventDuration_WithNullDates_ReturnsNA() {
        //Given
        Event eventWithNullDates = new Event(
                "Organizer",
                "Event",
                "Description",
                5, 20,
                "Location",
                null, // null start date
                LocalDate.of(2025, 12, 1),
                LocalTime.of(10, 0),
                LocalTime.of(15, 30),
                new BigDecimal("100.00"),
                new EventCategoryId(1L),
                "Requirements",
                "Equipment"
        );

        //When
        String duration = eventWithNullDates.calculateEventDuration();

        //Then
        assertEquals("N/A", duration);
    }

    @Test
    void isEmpty_WithValidName() {
        //Given in @BeforeEach

        //When
        boolean result = event.isEmpty();

        //Then
        assertFalse(result);
    }

    @Test
    void setEventId_Success() {
        //Given
        EventId eventId = new EventId(100L);

        //When
        event.setId(eventId);

        //Then
        assertEquals(eventId, event.getId());
    }

    @Test
    void setEventNumber_Success() {
        //Given & When
        event.setEventNumber("HIK-2025-42");

        //Then
        assertEquals("HIK-2025-42", event.getEventNumber());
    }
}