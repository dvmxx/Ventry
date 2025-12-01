package com.ventry.Ventry.domain.event;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Event {
    @EqualsAndHashCode.Include
    private EventId id;

    private String eventNumber; // e.g. HIK-2025-3
    private String organizer;
    private String name;
    private String description;
    private int minParticipants;
    private int maxParticipants;
    private String location;
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private BigDecimal price;
    private String category;
    private String requirement;
    private String equipment;
    private String additionalPackage;
    private BigDecimal additionalPackagePrice;

    public Event(String organizer, String name, String description, int minParticipants, int maxParticipants,
            String location, LocalDate startDate, LocalDate endDate, LocalTime startTime, LocalTime endTime,
            BigDecimal price, String category, String requirement, String equipment, String additionalPackage) {
        this.organizer = organizer;
        this.name = name;
        this.description = description;
        this.minParticipants = minParticipants;
        this.maxParticipants = maxParticipants;
        this.location = location;
        this.startDate = startDate;
        this.endDate = endDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.price = price;
        this.category = category;
        this.requirement = requirement;
        this.equipment = equipment;
        this.additionalPackage = additionalPackage;
    }

    // Method for turning date and time into human readable string
    public String calculateEventDuration() {
        LocalDateTime startDateTime = LocalDateTime.of(this.startDate, this.startTime);
        LocalDateTime endDateTime = LocalDateTime.of(this.endDate, this.endTime);

        // Calculate the duration using the java.time package
        Duration duration = Duration.between(startDateTime, endDateTime);

        // Turning the duration into a human readable format: dd, HH, mm
        long days = duration.toDays();
        duration = duration.minusDays(days);

        long hours = duration.toHours();
        duration = duration.minusHours(hours);

        long minutes = duration.toMinutes();

        StringBuilder result = new StringBuilder();

        // Conditional formating based on the values
        if (days > 0) {
            result.append(days).append(days == 1 ? " day" : " days");
        }
        if (hours > 0) {
            if (result.length() > 0)
                result.append(", ");
            result.append(hours).append(hours == 1 ? " hour" : " hours");
        }
        if (minutes > 0) {
            if (result.length() > 0)
                result.append(", ");
            result.append(minutes).append(minutes == 1 ? " minute" : " minutes");
        }

        return result.toString();
    }

    public boolean isEmpty() {
        return name.isEmpty();
    }
}
