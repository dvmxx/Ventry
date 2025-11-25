package com.ventry.Ventry.presentation.ui.form;

import com.ventry.Ventry.infrastructure.entity.EventEntity;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.infrastructure.entity.EventCategoryEntity;
import com.ventry.Ventry.application.validation.ValidDateRange;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@ValidDateRange
public class EventForm {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be less than 100 characters")
    private String name;

    private String location;
    private String description;
    private String organizer;
    private String category;

    @PositiveOrZero(message = "Minimum participants must be zero or more")
    private int minParticipants;

    @PositiveOrZero(message = "Maximum participants must be zero or more")
    private int maxParticipants;

    @FutureOrPresent(message = "Start date must be today or in the future")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime startTime;

    @DateTimeFormat(pattern = "HH:mm")
    private LocalTime endTime;

    @PositiveOrZero(message = "Price must be zero or more")
    private BigDecimal price;

    private String requirement;
    private String equipment;
    private String additionalPackage;

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getOrganizer() {
        return organizer;
    }

    public void setOrganizer(String organizer) {
        this.organizer = organizer;
    }

    public int getMinParticipants() {
        return minParticipants;
    }

    public void setMinParticipants(int minParticipants) {
        this.minParticipants = minParticipants;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getRequirement() {
        return requirement;
    }

    public void setRequirement(String requirement) {
        this.requirement = requirement;
    }

    public String getEquipment() {
        return equipment;
    }

    public void setEquipment(String equipment) {
        this.equipment = equipment;
    }

    public String getAdditionalPackage() {
        return additionalPackage;
    }

    public void setAdditionalPackage(String additionalPackage) {
        this.additionalPackage = additionalPackage;
    }

    public String toString() {
        return "EventForm{name='" + name + "', location='" + location + "', description='" + description +
                "', organizer='" + organizer + "', category='" + category + "', minParticipants=" + minParticipants +
                ", maxParticipants=" + maxParticipants + ", startDate=" + startDate + ", endDate=" + endDate +
                ", startTime=" + startTime + ", endTime=" + endTime + ", price=" + price +
                ", requirement='" + requirement + "', equipment='" + equipment +
                "', additionalPackage='" + additionalPackage + "'}";
    }

    public Event toEvent() {
        return new Event(
                this.organizer,
                this.name,
                this.description,
                this.minParticipants,
                this.maxParticipants,
                this.location,
                this.startDate,
                this.endDate,
                this.startTime,
                this.endTime,
                this.price,
                this.category,
                this.requirement,
                this.equipment,
                this.additionalPackage);
    }

    public EventCategoryEntity[] getEventCategories() {
        return EventCategoryEntity.values();
    }
}
