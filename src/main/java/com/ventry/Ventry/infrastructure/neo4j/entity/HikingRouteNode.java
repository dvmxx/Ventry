package com.ventry.Ventry.infrastructure.neo4j.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import com.ventry.Ventry.domain.hiking.PathDifficulty;
import java.util.ArrayList;
import java.util.List;

@Node("HikingRoute")
@Data
@NoArgsConstructor
public class HikingRouteNode {

    @Id
    private String id; //uuid

    private String name;
    private String description;
    private String region;
    private Integer totalDistance;
    private Integer totalElevation;
    private PathDifficulty overallDifficulty; //easy, medium, hard, expert

    @Relationship(type = "HAS_WAYPOINT", direction = Relationship.Direction.OUTGOING)
    private List<WaypointNode> waypoints = new ArrayList<>();

    public HikingRouteNode(String id, String name, String description, String region, Integer totalDistance, Integer totalElevation, PathDifficulty overallDifficulty) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.region = region;
        this.totalDistance = totalDistance;
        this.totalElevation = totalElevation;
        this.overallDifficulty = overallDifficulty;
    }
}
