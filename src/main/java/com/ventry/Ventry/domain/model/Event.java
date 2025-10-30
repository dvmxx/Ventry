package com.ventry.Ventry.domain.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long _id;
    private String _organizer;
    private String _name;
    private String _description;
    private int _minParticipants;
    private int _maxParticipants;
    private String _location;
    private LocalDate _startDate;
    private LocalDate _endDate;
    private LocalTime _startTime;
    private LocalTime _endTime;
    private int _price;
    private String _category;
    private String _requirement;
    private String _equipment;
    private String _additionalPackage;

    public Event() {
    };

    public Event(String name, String description, String organizer, int minParticipants, int maxParticipants,
            String location, LocalDate startDate, LocalDate endDate, LocalTime startTime, LocalTime endTime, int price,
            String category, String requirement, String equipment, String additionalPackage) {
        _name = name;
        _description = description;
        _organizer = organizer;
        _minParticipants = minParticipants;
        _maxParticipants = maxParticipants;
        _location = location;
        _startDate = startDate;
        _endDate = endDate;
        _startTime = startTime;
        _endTime = endTime;
        _price = price;
        _category = category;
        _requirement = requirement;
        _equipment = equipment;
        _additionalPackage = additionalPackage;
    }
};
