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

    public EventEntity(String eventNumber, String organizer, String name, String description, int minParticipants, int maxParticipants,
                       String location, LocalDate startDate, LocalDate endDate, LocalTime startTime, LocalTime endTime,
                       BigDecimal price, String category, String requirement, String equipment, String additionalPackage, BigDecimal additionalPackagePrice) {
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

};
