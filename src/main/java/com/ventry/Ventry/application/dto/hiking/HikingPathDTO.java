package com.ventry.Ventry.application.dto.hiking;

import com.ventry.Ventry.domain.hiking.PathDifficulty;

public record HikingPathDTO(
        String id,
        String startNodeId,
        String endNodeId,
        PathDifficulty difficulty,
        Double distance,
        Integer elevationGain,
        Integer estimatedMinutes,
        String surfaceType
) {}
