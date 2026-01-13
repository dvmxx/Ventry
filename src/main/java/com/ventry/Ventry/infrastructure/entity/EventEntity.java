package com.ventry.Ventry.infrastructure.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Table(name = "event")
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
    private Long categoryId;
    private String requirement;
    private String equipment;

    @ElementCollection
    @CollectionTable(name = "event_additional_package", joinColumns = @JoinColumn(name = "event_id"))
    @Column(name = "additional_package_id")
    private List<Long> additionalPackageIds = new ArrayList<>();

    public EventEntity(String organizer, String name, String description, int minParticipants, int maxParticipants,
                       String location, LocalDate startDate, LocalDate endDate, LocalTime startTime, LocalTime endTime,
                       BigDecimal price, Long categoryId, String requirement, String equipment) {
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
        this.categoryId = categoryId;
        this.requirement = requirement;
        this.equipment = equipment;
    }
}
