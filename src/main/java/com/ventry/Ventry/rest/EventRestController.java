package com.ventry.Ventry.rest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.persistence.EventRepository;

@RestController
@RequestMapping("/event")
public class EventRestController {

    @Autowired
    private EventRepository _repository;

    @PostMapping("/seeding")
    public String seeding() {
        List<Event> events = new ArrayList<>();
        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);
        LocalDate nextWeek = today.plusWeeks(1);
        events.add(new Event(
                "Java Streams Deep Dive",
                "An intensive half-day workshop covering advanced usage of Java Stream API and functional interfaces. Bring your laptop!",
                "CodeMasters Inc.",
                10, 30,
                "Online (Zoom Link)",
                tomorrow, tomorrow,
                LocalTime.of(9, 0), LocalTime.of(13, 0),
                BigDecimal.ZERO,
                "Technology",
                "Basic Java knowledge required.",
                "Laptop with JDK installed.",
                "Digital materials access."));

        events.add(new Event(
                "Alpine Peak Hike",
                "A challenging 3-day guided hiking and camping trip to summit the local peak. Physical fitness is a must.",
                "Mountain Guides LLC",
                5, 15,
                "Blackwood Forest Trailhead",
                nextWeek, nextWeek.plusDays(2),
                LocalTime.of(6, 0), LocalTime.of(18, 0),
                BigDecimal.valueOf(150),
                "Outdoor Adventure",
                "High fitness level, prior hiking experience.",
                "Backpack, tent, hiking boots, warm gear.",
                "Meals and transportation included."));
        events.add(new Event(
                "Beginner Watercolour Painting",
                "A relaxed evening class focusing on fundamental watercolour techniques and color theory.",
                "Artful Minds Studio",
                4, 8,
                "Studio 2B, Downtown Arts Center",
                today.plusMonths(1), today.plusMonths(1),
                LocalTime.of(18, 30), LocalTime.of(21, 0),
                BigDecimal.valueOf(45),
                "Arts & Crafts",
                "None.",
                "All painting supplies provided.",
                "Framing consultation."));
        _repository.saveAll(events);
        return "Success!";
    }
}
