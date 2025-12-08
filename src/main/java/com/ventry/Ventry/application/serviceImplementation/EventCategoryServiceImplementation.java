package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.event.EventCategoryDTO;
import com.ventry.Ventry.application.dto.event.CreateEventCategoryDTO;
import com.ventry.Ventry.application.mapper.EventCategoryDtoMapper;
import com.ventry.Ventry.application.service.EventCategoryService;
import com.ventry.Ventry.domain.event.EventCategory;
import com.ventry.Ventry.domain.event.EventCategoryId;
import com.ventry.Ventry.domain.repository.EventCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class EventCategoryServiceImplementation implements EventCategoryService {

    @Autowired
    private EventCategoryRepository eventCategoryRepository;

    @Autowired
    private EventCategoryDtoMapper eventCategoryDtoMapper;

    @Transactional
    @Override
    public EventCategoryDTO create(CreateEventCategoryDTO dto) {
        EventCategory eventCategory = eventCategoryDtoMapper.toDomain(dto);
        EventCategory saved = eventCategoryRepository.save(eventCategory);
        return eventCategoryDtoMapper.toDto(saved);
    }

    @Transactional
    @Override
    public EventCategoryDTO findById(Long id) {
        EventCategory eventCategory = eventCategoryRepository.findById(new EventCategoryId(id));
        if (eventCategory == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Event category not found");
        }
        return eventCategoryDtoMapper.toDto(eventCategory);
    }

    @Transactional
    @Override
    public List<EventCategoryDTO> findAll() {
        List<EventCategory> categories = eventCategoryRepository.findAll();
        return eventCategoryDtoMapper.toDtoList(categories);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        eventCategoryRepository.delete(new EventCategoryId(id));
    }
}
