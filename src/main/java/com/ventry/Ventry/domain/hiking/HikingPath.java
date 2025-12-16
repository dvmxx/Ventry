package com.ventry.Ventry.domain.hiking;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class HikingPath {
    private final String id;
    private final String startNodeId;
    private final String endNodeId;
    private final PathDifficulty difficulty;
    private final Double distance; //km
    private final Integer elevationGain; //m
    private final Integer estimatedMinutes;
    private final String surfaceType;

    public HikingPath(String id, String startNodeId, String endNodeId, PathDifficulty difficulty, Double distance, Integer elevationGain, Integer estimatedMinutes, String surfaceType) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Path id cannot be null or empty");
        }
        if (startNodeId == null || endNodeId == null) {
            throw new IllegalArgumentException("Path startNodeId and endNodeId cannot be null");
        }
        if (difficulty == null) {
            throw new IllegalArgumentException("Difficulty cannot be null");
        }

        this.id = id;
        this.startNodeId = startNodeId;
        this.endNodeId = endNodeId;
        this.difficulty = difficulty;
        this.distance = distance != null ? distance : 0.0;
        this.elevationGain = elevationGain != null ? elevationGain : 0;
        this.estimatedMinutes = estimatedMinutes != null ? estimatedMinutes : 0;
        this.surfaceType = surfaceType = surfaceType != null ? surfaceType : "TRAIL";
    }

    //is good for beginners
    public boolean isEasyPath() {
        return difficulty == PathDifficulty.EASY;
    }
}
