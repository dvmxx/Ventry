package com.ventry.Ventry.infrastructure.repositoryImplementation;

import java.time.LocalDate;
import java.util.*;

import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.infrastructure.entity.EventEntity;
import com.ventry.Ventry.infrastructure.jpa.JPABookingRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAEventRepository;
import com.ventry.Ventry.infrastructure.mapper.EventEntityMapper;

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
        // Save mapped event with the jpa repository
        EventEntity entity = jpaEventRepository.save(eventEntityMapper.toEntity(event));
        // return the newly created entity as a domain object
        return eventEntityMapper.toDomain(entity);
    }

    @Override
    public Event findEventById(com.ventry.Ventry.domain.event.EventId eventId) {
        Optional<EventEntity> entityOptional = jpaEventRepository.findById(eventId.value());

        // Checking if event is present
        if (entityOptional.isPresent()) {
            return eventEntityMapper.toDomain(entityOptional.get());
        }

        // Returns an empty object if the event does not exist
        return new Event();
    }

    public List<Event> findEventByStartDate(LocalDate startDate) {
        List<EventEntity> entityList = jpaEventRepository.findEventByStartDate(startDate, Sort.by("startTime").ascending());

        // List mapping method from mapper to map all events
        List<Event> eventList = eventEntityMapper.toDomainList(entityList);

        // eventList is empty if no events are found
        return eventList;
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
    public int getAvailableCapacityForEvent(com.ventry.Ventry.domain.event.EventId eventId) {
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
