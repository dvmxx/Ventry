package com.ventry.Ventry.domain.model;

import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.domain.validation.EventValidationResult;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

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

    // Constructors
    public Event(String eventNumber, String organizer, String name, String description, int minParticipants,
                 int maxParticipants, String location, LocalDate startDate, LocalDate endDate, LocalTime startTime,
                 LocalTime endTime, BigDecimal price, String category, String requirement, String equipment,
                 String additionalPackage, BigDecimal additionalPackagePrice) {
        this.eventNumber = eventNumber;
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
        this.additionalPackagePrice = additionalPackagePrice;
    }

    public Event()  {
        this.eventNumber = "";
    }

    // Getters
    public String getEventNumber() {
        return eventNumber;
    }

    public String getOrganizer() {
        return organizer;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getMinParticipants() {
        return minParticipants;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public String getLocation() {
        return location;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    public String getRequirement() {
        return requirement;
    }

    public String getEquipment() {
        return equipment;
    }

    public String getAdditionalPackage() {
        return additionalPackage;
    }

    public BigDecimal getAdditionalPackagePrice() {
        return additionalPackagePrice;
    }

    public boolean isEmpty() {
        return eventNumber.isEmpty();
    }

    // Business logic
    public EventValidationResult validate() {

        EventValidationResult validation = new EventValidationResult();

        if (eventNumber.length() < 3) {
            validation.setSuccess(false);
            validation.setEventNumber("Event Number must be more then 3 Characters");
        }

        return validation;
    }
}
