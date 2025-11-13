package com.ventry.Ventry.infrastructure.adapter;

import com.ventry.Ventry.domain.dto.EventDTO;
import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.infrastructure.entity.BookingEntity;
import com.ventry.Ventry.infrastructure.entity.EventEntity;
import com.ventry.Ventry.domain.repository.EventRepository;
import com.ventry.Ventry.infrastructure.jpa.JPAEventRepository;
import com.ventry.Ventry.infrastructure.mapper.EventEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EventRepositoryAdapter implements EventRepository {

    @Autowired
    private JPAEventRepository jpaEventRepository;

    @Autowired
    private EventEntityMapper eventEntityMapper;

    @Override
    public void save(Event event) {
        EventEntity entity = eventEntityMapper.toEntity(event);
        jpaEventRepository.save(entity);
    }

    @Override
    public Event findByNumber(String eventNumber) {

        Optional<EventEntity> entity = jpaEventRepository.findByEventNumber(eventNumber);

        if (entity.isEmpty()) {
            return new Event();
        }
        else {
            return eventEntityMapper.toDomain(entity.get());

        }
    }

    @Override
    public List<Event> findAll() {

        List<EventEntity> entityList = jpaEventRepository.findAll();
        List<Event> eventList = new ArrayList<Event>();

        for (EventEntity entity : entityList) {

            eventList.add(eventEntityMapper.toDomain(entity));
        }

        return eventList;
    }
}
