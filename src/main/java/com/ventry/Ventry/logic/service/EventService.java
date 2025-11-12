package com.ventry.Ventry.logic.service;

import com.ventry.Ventry.infrastructure.entity.Event;

import java.util.List;

public interface EventService {

    public void saveEvent();

    public Event findEventbyId(Long eventId);

    public List<Event> findAll();

    public String calculateEventDuration(Long eventId);

}
