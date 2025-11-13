package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.mapper.EventDtoMapper;
import com.ventry.Ventry.domain.dto.EventDTO;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.domain.validation.EventValidationResult;
import com.ventry.Ventry.infrastructure.entity.EventEntity;

import com.ventry.Ventry.presentation.form.EventForm;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EventServiceImplementation implements EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    EventDtoMapper eventDtoMapper;

    @Transactional
    public EventValidationResult saveEvent(EventForm eventForm) {
        eventRepository.save(eventForm.toEvent());
    }

    @Override
    public EventDTO getEmptyEventDTO() {

        return eventDtoMapper.toDTO(new Event());
    }


    @Override
    public EventValidationResult saveEvent(EventDTO dto) {

        Event event = eventDtoMapper.toDomainFromDTO(dto);
        EventValidationResult validation = event.validate();

        if(validation.isSuccess()) {
            eventRepository.save(event);
            return validation;
        }
        else {
            return validation;
        }
    }

    @Transactional
    @Override
    public EventDTO findEventByEventNumber(String eventNumber){
        Event event = eventRepository.findByNumber(eventNumber);
        if (event.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        return eventDtoMapper.toDTO(event);
    }

    public List<EventDTO> findAll() {
        List<Event> eventList = eventRepository.findAll();
        List<EventDTO> dtoList = new ArrayList<EventDTO>();

        for (Event event : eventList) {
            dtoList.add(eventDtoMapper.toDTO(event));
        }

        return dtoList;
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
