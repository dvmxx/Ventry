package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventCategoryId;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventCategoryRepository {
    EventCategory save(EventCategory eventCategory);

    EventCategory findById(EventCategoryId id);

    List<EventCategory> findAll();

    void delete(EventCategoryId id);
}
