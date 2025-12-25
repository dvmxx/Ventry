package com.ventry.Ventry.domain.hiking;

import lombok.Data;

@Data
public class HikingNode {
    private final String id;
    private final String name;
    private final Double latitude;
    private final Double longitude;
    private final Integer altitude; //abv sea level
    private final String description;
    private final NodeType nodeType;

    public enum NodeType {
        START,
        WAYPOINT, //point along route
        JUNCTION, //paths split
        DESTINATION
    }

    public HikingNode(String id, String name, Double latitude, Double longitude, Integer altitude, String description, NodeType nodeType) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Node id cannot be null or empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Node name cannot be null or empty");
        }

        this.id = id;
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.altitude = altitude != null ? altitude : 0;
        this.description = description;
        this.nodeType = nodeType != null ? nodeType : NodeType.WAYPOINT;
    }

    //check if start
    public boolean isStart() {
        return nodeType == NodeType.START;
    }

    //check if destination
    public boolean isDestination() {
        return nodeType == NodeType.DESTINATION;
    }
}
