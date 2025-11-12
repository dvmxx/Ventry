package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.model.Event;

public interface EventRepository {
    public void saveEvent(Event event);
}
