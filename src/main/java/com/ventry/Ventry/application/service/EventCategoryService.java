package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.event.EventCategoryDTO;
import com.ventry.Ventry.application.dto.event.CreateEventCategoryDTO;

import java.util.List;

public interface EventCategoryService {
    EventCategoryDTO create(CreateEventCategoryDTO dto);

    EventCategoryDTO findById(Long id);

    List<EventCategoryDTO> findAll();

    void delete(Long id);
}
