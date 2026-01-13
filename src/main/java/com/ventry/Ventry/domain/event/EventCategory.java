package com.ventry.Ventry.domain.event;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class EventCategory {
    @EqualsAndHashCode.Include
    private EventCategoryId id;

    private String name;
    private String description;

    public EventCategory(EventCategoryId id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public EventCategoryId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public boolean isEmpty() {
        return name == null || name.isEmpty();
    }
}
