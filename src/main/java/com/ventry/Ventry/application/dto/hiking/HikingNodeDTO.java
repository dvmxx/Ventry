package com.ventry.Ventry.application.dto.hiking;

import com.ventry.Ventry.domain.hiking.HikingNode.NodeType;

public record HikingNodeDTO(
        String id,
        String name,
        Double latitude,
        Double longitude,
        Integer altitude,
        String description,
        NodeType nodeType
) {}
