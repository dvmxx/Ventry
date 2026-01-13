package com.ventry.Ventry.domain.hiking;

public enum PathDifficulty {
    EASY("Easy"),
    MEDIUM("Medium"),
    HARD("Hard"),
    EXPERT("Expert");

    private final String description;

    PathDifficulty(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}