package com.ventry.Ventry.application.service;

import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.infrastructure.entity.EventEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAEventRepository;
import com.ventry.Ventry.presentation.form.EventForm;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    JPABookingRepository bookingRepository;

    @Transactional
    public void saveEvent(EventForm eventForm) {
        eventRepository.save(eventForm.toEvent());
    }

    @Override
    public void saveEvent() {
        
    }

    @Transactional
    public EventEntity findEventbyId(Long eventId){
        Optional<EventEntity> eventOptional = eventRepository.findById(eventId);
        if (eventOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        return eventOptional.get();
    }

    public List<EventEntity> findAll() {
        return eventRepository.findAll();
    }

    @Transactional
    public String calculateEventDuration(Long eventId){
        // Formatter for the calculation
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        // Fetch the event data - check if event with the id is in the database
        Optional<EventEntity> eventOptional = eventRepository.findById(eventId);
        if (eventOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        EventEntity eventEntity = eventOptional.get();

        // Parse sepperated dates and times into one variable for calculation
        LocalDateTime startDateTime = LocalDateTime.of(eventEntity.getStartDate(), eventEntity.getStartTime());
        LocalDateTime endDateTime = LocalDateTime.of(eventEntity.getEndDate(), eventEntity.getEndTime());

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
            if (result.length() > 0) result.append(", ");
            result.append(hours).append(hours == 1 ? " hour" : " hours");
        }
        if (minutes > 0) {
            if (result.length() > 0) result.append(", ");
            result.append(minutes).append(minutes == 1 ? " minute" : " minutes");
        }

        return result.toString();
    }

    public int findAvailableEventPlaces(Long eventId) {

        Optional<EventEntity> eventOptional = JPAEventRepository.findById(eventId);
        if (eventOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        EventEntity eventEntity = eventOptional.get();

        int takenPlaces = bookingRepository.sumParticipantsByEventId(eventEntity.getId());
        return eventEntity.getMaxParticipants() - takenPlaces;
    }

}
