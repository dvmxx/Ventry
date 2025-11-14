package com.ventry.Ventry.presentation.service;

import com.ventry.Ventry.infrastructure.entity.EventEntity;

import java.util.List;

public interface EventService {

    public void saveEvent();

    public EventEntity findEventbyId(Long eventId);

    public List<EventEntity> findAll();

    public String calculateEventDuration(Long eventId);

}
