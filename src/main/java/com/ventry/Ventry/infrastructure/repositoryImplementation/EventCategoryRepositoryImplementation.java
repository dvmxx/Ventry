package com.ventry.Ventry.infrastructure.repositoryImplementation;

import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventCategoryId;
import com.ventry.Ventry.domain.repository.EventCategoryRepository;
import com.ventry.Ventry.infrastructure.entity.EventCategoryEntity;
import com.ventry.Ventry.infrastructure.jpa.JPAEventCategoryRepository;
import com.ventry.Ventry.infrastructure.mapper.EventCategoryEntityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EventCategoryRepositoryImplementation implements EventCategoryRepository {

    @Autowired
    JPAEventCategoryRepository jpaEventCategoryRepository;

    @Autowired
    EventCategoryEntityMapper eventCategoryEntityMapper;

    @Override
    public EventCategory save(EventCategory eventCategory) {
        EventCategoryEntity entity = jpaEventCategoryRepository.save(
                eventCategoryEntityMapper.toEntity(eventCategory));
        return eventCategoryEntityMapper.toDomain(entity);
    }

    @Override
    public EventCategory findById(EventCategoryId id) {
        Optional<EventCategoryEntity> entityOptional = jpaEventCategoryRepository.findById(id.value());

        if (entityOptional.isPresent()) {
            return eventCategoryEntityMapper.toDomain(entityOptional.get());
        }

        return null;
    }

    @Override
    public List<EventCategory> findAll() {
        List<EventCategoryEntity> entityList = jpaEventCategoryRepository.findAll();
        return eventCategoryEntityMapper.toDomainList(entityList);
    }

    @Override
    public void delete(EventCategoryId id) {
        jpaEventCategoryRepository.deleteById(id.value());
    }
}
