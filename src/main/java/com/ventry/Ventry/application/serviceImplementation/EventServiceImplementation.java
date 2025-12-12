package com.ventry.Ventry.application.serviceImplementation;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.ventry.Ventry.application.dto.event.CreateEventDTO;
import com.ventry.Ventry.application.dto.event.EventDTO;
import com.ventry.Ventry.application.mapper.EventDtoMapper;
import com.ventry.Ventry.application.service.EventService;
import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.EventRepository;

@Service
public class EventServiceImplementation implements EventService {

    @Autowired
    private final ResourcePatternResolver resourceResolver;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private EventDtoMapper eventDtoMapper;

    @Autowired
    public EventServiceImplementation(ResourcePatternResolver resourceResolver) {
        this.resourceResolver = resourceResolver;
    }

    @Transactional
    @Override
    public EventDTO createEvent(CreateEventDTO dto) {
        // DTO to Domain
        Event event = eventDtoMapper.toDomain(dto);

        // Save
        Event savedEvent = eventRepository.saveEvent(event);

        // Domain to DTO with fields
        return eventDtoMapper.toDto(savedEvent);

    }

    @Transactional
    @Override
    public EventDTO findEventById(Long eventId) {
        Event event = eventRepository.findEventById(new EventId(eventId));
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
    }

    @Transactional
    @Override
    public List<EventDTO> findAll() {
        List<Event> events = eventRepository.listAllEvents();

        return eventDtoMapper.toDtoList(events);
    }

    @Override
    public List<String> getEventImages(EventId eventId) {
        String pattern = "classpath:static/uploads/events/" + eventId.value() + "/*.{jpg,jpeg,png,gif,webp}";

        try {
            Resource[] resources = resourceResolver.getResources(pattern);

            if (resources.length == 0) {
                return new ArrayList<>();
            }
            return Arrays.stream(resources)
                    .map(resource -> {
                        String fileName = resource.getFilename();
                        return "/uploads/events/" + eventId.value() + "/" + fileName;
                    })
                    .collect(Collectors.toList());

        } catch (IOException e) {
            System.err.println("Error reading static resources from classpath: " + e.getMessage());
            return new ArrayList<>();
        }
        // File uploadsDir = new File("src/main/resources/static/uploads/events/" +
        // eventId.value());

        // if (!uploadsDir.exists() || !uploadsDir.isDirectory()) {
        // return new ArrayList<>();
        // }

        // File[] files = uploadsDir.listFiles((dir, name) -> {
        // String lowerName = name.toLowerCase();
        // return lowerName.endsWith(".jpg") ||
        // lowerName.endsWith(".jpeg") ||
        // lowerName.endsWith(".png") ||
        // lowerName.endsWith(".gif") ||
        // lowerName.endsWith(".webp");
        // });

        // if (files == null || files.length == 0) {
        // return new ArrayList<>();
        // }

        // return Arrays.stream(files)
        // .map(file -> "/uploads/events/" + eventId.value() + "/" + file.getName())
        // .collect(Collectors.toList());
    }

    @Override
    public EventCategory[] getEventCategories() {
        return EventCategory.values();
    }

}