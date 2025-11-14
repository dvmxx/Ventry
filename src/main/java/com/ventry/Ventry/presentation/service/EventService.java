package com.ventry.Ventry.presentation.service;

import com.ventry.Ventry.domain.event.Event;
import com.ventry.Ventry.presentation.ui.form.EventForm;

import java.util.List;

public interface EventService {

    public void saveEvent(EventForm eventForm);

    public Event findEventbyId(Long eventId);

    public List<Event> findAll();

    public String getEventDuration(Long eventId);

    public int findAvailableEventPlaces(Long eventId);

}
