package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class EventEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String eventNumber;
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

    public EventEntity() {
    };

    public EventEntity(String organizer, String name, String description, int minParticipants, int maxParticipants,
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
        this.additionalPackagePrice = new BigDecimal("0.0");
    }

    // Getters

    public Long getId() {
        return id;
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
};
