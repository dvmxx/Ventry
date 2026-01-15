package com.ventry.Ventry.infrastructure.repositoryImplementation;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.EventEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAEventRepository;
import com.ventry.Ventry.infrastructure.mapper.EventEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

@Repository
public class EventRepositoryImplementation implements EventRepository {

    @Autowired
    JPAEventRepository jpaEventRepository;

    @Autowired
    EventEntityMapper eventEntityMapper;

    @Autowired
    JPABookingRepository jpaBookingRepository;

    @Override
    public Event saveEvent(Event event) {
        // Map event to entity
        EventEntity entity = eventEntityMapper.toEntity(event);

        // Set additional package IDs
        List<Long> packageIds = event.getAdditionalPackages().stream()
                .map(id -> id.value())
                .collect(Collectors.toList());
        entity.setAdditionalPackageIds(packageIds);

        // Save mapped event with the jpa repository
        EventEntity savedEntity = jpaEventRepository.save(entity);

        // return the newly created entity as a domain object
        return eventEntityMapper.toDomain(savedEntity);
    }

    @Override
    public Event findEventById(EventId eventId) {
        Optional<EventEntity> entityOptional = jpaEventRepository.findById(eventId.value());

        // Checking if event is present
        if (entityOptional.isPresent()) {
            return eventEntityMapper.toDomain(entityOptional.get());
        }

        // Returns null if the event does not exist
        return null;
    }

    public List<Event> findEventByStartDate(LocalDate startDate) {
        List<EventEntity> entityList = jpaEventRepository.findEventByStartDate(startDate, Sort.by("startTime").ascending());

        // List mapping method from mapper to map all events
        List<Event> eventList = eventEntityMapper.toDomainList(entityList);

        // eventList is empty if no events are found
        return eventList;
    }

    @Override
    public List<Event> findByName(String name) {
        List<EventEntity> entityList = jpaEventRepository.findByNameContainingIgnoreCase(name);
        return eventEntityMapper.toDomainList(entityList);
    }


    @Override
    public List<Event> listAllEvents() {
        List<EventEntity> entityList = jpaEventRepository.findAll();

        // List mapping method from mapper to map all events
        List<Event> eventList = eventEntityMapper.toDomainList(entityList);

        // eventList is empty if no events are found
        return eventList;
    }

    @Override
    public List<Event> findByNameAndPriceLessThanEqual(String name, Double price) {
        List<EventEntity> entityList = jpaEventRepository.findByNameContainingIgnoreCaseAndPriceLessThanEqual(name, price);
        return eventEntityMapper.toDomainList(entityList);
    }

    @Override
    public List<Event> findByPriceLessThanEqual(Double price) {
        List<EventEntity> entityList = jpaEventRepository.findByPriceLessThanEqual(price);
        return eventEntityMapper.toDomainList(entityList);
    }

    @Override
    public List<Event> findByNameAndPriceLessThanEqualAndCategoryId(String name, Double price, Long categoryId) {
        List<EventEntity> entityList = jpaEventRepository.findByNameContainingIgnoreCaseAndPriceLessThanEqualAndCategoryId(name, price, categoryId);
        return eventEntityMapper.toDomainList(entityList);
    }

    @Override
    public List<Event> findByNameAndCategoryId(String name, Long categoryId) {
        List<EventEntity> entityList = jpaEventRepository.findByNameContainingIgnoreCaseAndCategoryId(name, categoryId);
        return eventEntityMapper.toDomainList(entityList);
    }

    @Override
    public List<Event> findByPriceLessThanEqualAndCategoryId(Double price, Long categoryId) {
        List<EventEntity> entityList = jpaEventRepository.findByPriceLessThanEqualAndCategoryId(price, categoryId);
        return eventEntityMapper.toDomainList(entityList);
    }

    @Override
    public List<Event> findByCategoryId(Long categoryId) {
        List<EventEntity> entityList = jpaEventRepository.findByCategoryId(categoryId);
        return eventEntityMapper.toDomainList(entityList);
    }

    @Override
    public int getAvailableCapacityForEvent(EventId eventId) {
        // Return 0 if eventId is null (event not persisted yet)
        if (eventId == null) {
            return 0;
        }

        // Get booking count
        int bookingCount = jpaBookingRepository.sumParticipantsByEventId(eventId.value());

        // Get event
        Optional<EventEntity> entityOptional = jpaEventRepository.findById(eventId.value());
        if (entityOptional.isPresent()) {
            EventEntity entity = entityOptional.get();
            return entity.getMaxParticipants() - bookingCount;
        }
        return 0; //maybe work on it later? -1? Coalesce? event not present vs. no capacity
    }
}
