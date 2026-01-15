package com.ventry.Ventry.domain.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.domain.event.EventId;

@Repository
public interface EventRepository {
    public Event saveEvent(Event event);

    public Event findEventById(EventId eventId);

    public List<Event> findEventByStartDate(LocalDate startDate);

    public List<Event> findByName(String name);

    public List<Event> listAllEvents();

    public List<Event> findByNameAndPriceLessThanEqual(String name, Double price);

    public List<Event> findByPriceLessThanEqual(Double price);

    public List<Event> findByNameAndPriceLessThanEqualAndCategoryId(String name, Double price, Long categoryId);

    public List<Event> findByNameAndCategoryId(String name, Long categoryId);

    public List<Event> findByPriceLessThanEqualAndCategoryId(Double price, Long categoryId);

    public List<Event> findByCategoryId(Long categoryId);

    public int getAvailableCapacityForEvent(EventId eventId);
}
