package com.ventry.Ventry.application.dto.hiking;

import com.ventry.Ventry.domain.hiking.PathDifficulty;

import java.util.List;

public record HikingRouteDTO (
        String id,
        String name,
        String description,
        String region,
        List<HikingNodeDTO> nodes,
        List<HikingPathDTO> paths,
        Integer totalDistance,
        Integer totalElevation,
        PathDifficulty overallDifficulty
) {}
