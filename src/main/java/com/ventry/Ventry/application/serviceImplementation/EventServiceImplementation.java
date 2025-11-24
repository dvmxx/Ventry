package com.ventry.Ventry.application.serviceImplementation;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.application.mapper.EventDtoMapper;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;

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
        return eventDtoMapper.toDto(savedEvent);

    }

    @Transactional
    @Override
    public EventDTO findEventById(Long eventId) {
        Event event = eventRepository.findEventById(eventId);
        if (event.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found");
        }

        return eventDtoMapper.toDto(event);
    }

    @Transactional
    @Override
    public List<EventDTO> findEventByStartDate(LocalDate date) {
        List<Event> events = eventRepository.findEventByStartDate(date);

        return eventDtoMapper.toDtoList(events);
//        Map all events given, enrich them and put back in list
//        return events.stream()
//                .map(event -> enrichEventDto(event, eventDtoMapper.toDto(event)))
//                .collect(Collectors.toList());

    }

    @Transactional
    @Override
    public List<EventDTO> findAll() {
        List<Event> events = eventRepository.listAllEvents();

        return eventDtoMapper.toDtoList(events);

//        Map all events given, enrich them and put back in list
//        return events.stream()
//                .map(event -> enrichEventDto(event, eventDtoMapper.toDto(event)))
//                .collect(Collectors.toList());
    }

    @Override
    public List<String> getEventImages(Long eventId) {
        File uploadsDir = new File("uploads/events/" + eventId);

        if (!uploadsDir.exists() || !uploadsDir.isDirectory()) {
            return new ArrayList<>();
        }

        File[] files = uploadsDir.listFiles((dir, name) -> {
            String lowerName = name.toLowerCase();
            return lowerName.endsWith(".jpg") ||
                    lowerName.endsWith(".jpeg") ||
                    lowerName.endsWith(".png") ||
                    lowerName.endsWith(".gif") ||
                    lowerName.endsWith(".webp");
        });

        if (files == null || files.length == 0) {
            return new ArrayList<>();
        }

        return Arrays.stream(files)
                .map(file -> "/events/" + eventId + "/" + file.getName())
                .collect(Collectors.toList());
    }

    //helper
//    private EventDTO enrichEventDto(Event event, EventDTO dto) {
//        return new EventDTO(
//                dto.id(),
//                dto.eventNumber(),
//                dto.name(),
//                dto.description(),
//                dto.organizer(),
//                dto.location(),
//                dto.startDate(),
//                dto.endDate(),
//                dto.startTime(),
//                dto.endTime(),
//                dto.price(),
//                dto.category(),
//                dto.minParticipants(),
//                dto.maxParticipants(),
//                eventRepository.getAvailableCapacityForEvent(event.getId()),
//                dto.duration(),
//                dto.requirement(),
//                dto.equipment(),
//                dto.additionalPackage(),
//                dto.additionalPackagePrice()
//        );
}