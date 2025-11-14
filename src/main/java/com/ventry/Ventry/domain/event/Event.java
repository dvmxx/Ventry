package com.ventry.Ventry.domain.event;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Event {
    private Long id;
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

    public Event() {
    }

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

    // Getters
    public Long getId() {
        return id;
    }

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

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setEventNumber(String eventNumber) {
        this.eventNumber = eventNumber;
    }

    public void setOrganizer(String organizer) {
        this.organizer = organizer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMinParticipants(int minParticipants) {
        this.minParticipants = minParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setRequirement(String requirement) {
        this.requirement = requirement;
    }

    public void setEquipment(String equipment) {
        this.equipment = equipment;
    }

    public void setAdditionalPackage(String additionalPackage) {
        this.additionalPackage = additionalPackage;
    }

    public void setAdditionalPackagePrice(BigDecimal additionalPackagePrice) {
        this.additionalPackagePrice = additionalPackagePrice;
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
