package com.ventry.Ventry.domain.validation;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class EventValidationResult {

    private boolean success;
    private String eventNumber; //e.g. HIK-2025-3
    private String organizer;
    private String name;
    private String description;
    private String minParticipants;
    private String maxParticipants;
    private String location;
    private String startDate;
    private String endDate;
    private String startTime;
    private String endTime;
    private String price;
    private String category;
    private String requirement;
    private String equipment;
    private String additionalPackage;
    private String additionalPackagePrice;

    // Constructors
    public EventValidationResult() {
        this.success = true;
        this.eventNumber = "";
        this.organizer = "";
        this.name = "";
        this.description = "";
        this.minParticipants = "";
        this.maxParticipants = "";
        this.location = "";
        this.startDate = "";
        this.endDate = "";
        this.startTime = "";
        this.endTime = "";
        this.price = "";
        this.category = "";
        this.requirement = "";
        this.equipment = "";
        this.additionalPackage = "";
        this.additionalPackagePrice = "";
    }

    // Getter

    public boolean isSuccess() {
        return success;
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

    public String getMinParticipants() {
        return minParticipants;
    }

    public String getMaxParticipants() {
        return maxParticipants;
    }

    public String getLocation() {
        return location;
    }

    public String getStartDate() {
        return startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getPrice() {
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

    public String getAdditionalPackagePrice() {
        return additionalPackagePrice;
    }

    // Setter

    public void setSuccess(boolean success) {
        this.success = success;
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

    public void setMinParticipants(String minParticipants) {
        this.minParticipants = minParticipants;
    }

    public void setMaxParticipants(String maxParticipants) {
        this.maxParticipants = maxParticipants;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setPrice(String price) {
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

    public void setAdditionalPackagePrice(String additionalPackagePrice) {
        this.additionalPackagePrice = additionalPackagePrice;
    }
}


