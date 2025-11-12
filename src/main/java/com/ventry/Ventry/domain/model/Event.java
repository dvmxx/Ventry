package com.ventry.Ventry.domain.model;


import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

public class Event {
    private String eventNumber; //e.g. HIK-2025-3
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

    public int getAvailableParticipants() {
        return 1;
    }

    public String getDuration() {
        return Duration.between(startDate, endDate).toMinutes() + " minutes";   //#task-224
    }
}
