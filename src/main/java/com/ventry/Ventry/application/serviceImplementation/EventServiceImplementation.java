package com.ventry.Ventry.application.serviceImplementation;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.ventry.Ventry.domain.hiking.HikingRouteId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ventry.Ventry.application.exception.EventNotFoundException;
import com.ventry.Ventry.application.exception.InvalidDateRangeException;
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
    private EventRepository eventRepository;

    @Autowired
    private EventDtoMapper eventDtoMapper;

    @Transactional
    @Override
    public EventDTO createEvent(CreateEventDTO dto) {
        if (dto.endDate() != null && dto.startDate() != null && dto.endDate().isBefore(dto.startDate())) {
            throw new InvalidDateRangeException("End date must be on or after start date");
        }
        // DTO to Domain
        Event event = eventDtoMapper.toDomain(dto);

        // Optional hiking route if provided
        if (dto.hikingRouteId() != null && !dto.hikingRouteId().isBlank()) {
            event.setHikingRouteId(HikingRouteId.of(dto.hikingRouteId()));
        }

        // Save
        Event savedEvent = eventRepository.saveEvent(event);

        // Domain to DTO with fields
        return eventDtoMapper.toDto(savedEvent);

    }

    @Transactional
    @Override
    public EventDTO findEventById(Long eventId) {
        Event event = eventRepository.findEventById(new EventId(eventId));
        if (event == null || event.getId() == null) {
            throw new EventNotFoundException(eventId);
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
    public List<EventDTO> findByName(String name, Double maxPrice) {
        List<Event> events;
        if (maxPrice != null) {
            events = eventRepository.findByNameAndPriceLessThanEqual(name, maxPrice);
        } else {
            events = eventRepository.findByName(name);
        }
        return eventDtoMapper.toDtoList(events);
    }

    @Transactional
    @Override
    public List<EventDTO> findAll(Double maxPrice) {
        List<Event> events;
        if (maxPrice != null) {
            events = eventRepository.findByPriceLessThanEqual(maxPrice);
        } else {
            events = eventRepository.listAllEvents();
        }
        return eventDtoMapper.toDtoList(events);
    }

    @Transactional
    @Override
    public List<EventDTO> findAllFiltered(String name, Double maxPrice, Long categoryId) {
        if (name != null && !name.isEmpty() && maxPrice != null && categoryId != null) {
            return eventDtoMapper.toDtoList(
                    eventRepository.findByNameAndPriceLessThanEqualAndCategoryId(name, maxPrice, categoryId));
        } else if (name != null && !name.isEmpty() && maxPrice != null) {
            return eventDtoMapper.toDtoList(eventRepository.findByNameAndPriceLessThanEqual(name, maxPrice));
        } else if (name != null && !name.isEmpty() && categoryId != null) {
            return eventDtoMapper.toDtoList(eventRepository.findByNameAndCategoryId(name, categoryId));
        } else if (maxPrice != null && categoryId != null) {
            return eventDtoMapper
                    .toDtoList(eventRepository.findByPriceLessThanEqualAndCategoryId(maxPrice, categoryId));
        } else if (name != null && !name.isEmpty()) {
            return findByName(name, null);
        } else if (maxPrice != null) {
            return findAll(maxPrice);
        } else if (categoryId != null) {
            return eventDtoMapper.toDtoList(eventRepository.findByCategoryId(categoryId));
        } else {
            return findAll(null);
        }
    }

    @Override
    public List<String> getEventImages(EventId eventId) {
        if (eventId == null) {
            return new ArrayList<>();
        }

        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();

        try {
            String pattern = "classpath*:static/uploads/events/" + eventId.value() + "/*";
            Resource[] resources = resolver.getResources(pattern);

            return Arrays.stream(resources)
                    .map(Resource::getFilename)
                    .filter(name -> name != null)
                    .map(name -> "/uploads/events/" + eventId.value() + "/" + name)
                    .collect(Collectors.toList());

        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    // @Override
    // public List<String> getEventImages(EventId eventId) {
    // // Return empty list if eventId is null (event not persisted yet)
    // if (eventId == null) {
    // return new ArrayList<>();
    // }

    // File uploadsDir = new File("uploads/events/" + eventId.value());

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
    // }

}