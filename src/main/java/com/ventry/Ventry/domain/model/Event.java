package com.ventry.Ventry.domain.model;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;

@Entity
@Transactional
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_name")
    private String eventName;

    @Column(name = "event_description")
    private String eventDescription;

    public Event() {
    };

    public Event(String name, String description) {
        this.eventName = name;
        this.eventDescription = description;
    }

    public String getEventName() {
        return eventName;
    }

    public String getEventDescription() {
        return eventDescription;
    }

    @Override
    public String toString() {
        return "Event{id=" + Long.toString(id) + "name" + this.eventName + "description=" + this.eventDescription + "}";
    }
};
