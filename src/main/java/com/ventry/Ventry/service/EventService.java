package com.ventry.Ventry.service;

import com.ventry.Ventry.domain.model.Event;
import com.ventry.Ventry.ui.form.EventForm;

import java.util.List;

public interface EventService {

    public void saveEvent();

    public Event findEventbyId(Long eventId);

    public List<Event> findAll();

    public String calculateEventDuration(Long eventId);

}
