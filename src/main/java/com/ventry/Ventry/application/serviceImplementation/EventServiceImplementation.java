package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.application.mapper.EventDtoMapper;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.BookingRepository;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.presentation.ui.form.EventForm;

import java.util.List;
import java.util.stream.Collectors;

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
    private EventDtoMapper eventDtoMapper;

    @Transactional
    @Override
    public EventDTO createEvent(CreateEventDTO dto) {
        //DTO to Domain
        Event event = eventDtoMapper.toDomain(dto);

        //Save
        Event savedEvent = eventRepository.saveEvent(event);

        //Domain to DTO with fields
        return enrichEventDto(savedEvent, eventDtoMapper.toDto(savedEvent));

    }

    @Transactional
    @Override
    public EventDTO findEventById(Long eventId) {
        Event event = eventRepository.findEventById(eventId);
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        EventDTO dto = eventDtoMapper.toDto(event);

        //enriched pre-calced fields
        return enrichEventDto(event, dto);


    }

    @Transactional
    @Override
    public List<EventDTO> findAll() {
        List<Event> events = eventRepository.listAllEvents();

        // Map all events given, enrich them and put back in list
        return events.stream()
                .map(event -> enrichEventDto(event, eventDtoMapper.toDto(event)))
                .collect(Collectors.toList());
    }

    @Override
    public String getEventDuration(Long eventId) {
        Event event = eventRepository.findEventById(eventId);
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }
        return event.calculateEventDuration(); //domain meth
    }

    @Override
    public int findAvailableEventPlaces(Long eventId) {
        return eventRepository.getAvailableCapacityForEvent(eventId);
    }

    //helper
    private EventDTO enrichEventDto(Event event, EventDTO dto) {
        return new EventDTO(
                dto.id(),
                dto.eventNumber(),
                dto.name(),
                dto.description(),
                dto.organizer(),
                dto.location(),
                dto.startDate(),
                dto.endDate(),
                dto.startTime(),
                dto.endTime(),
                dto.price(),
                dto.category(),
                dto.minParticipants(),
                dto.maxParticipants(),
                eventRepository.getAvailableCapacityForEvent(event.getId()),
                event.calculateEventDuration(),
                dto.requirement(),
                dto.equipment(),
                dto.additionalPackage(),
                dto.additionalPackagePrice()
        );
    }
}