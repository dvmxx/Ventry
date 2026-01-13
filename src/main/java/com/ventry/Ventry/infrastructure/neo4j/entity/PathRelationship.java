package com.ventry.Ventry.infrastructure.neo4j.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.RelationshipProperties;
import org.springframework.data.neo4j.core.schema.TargetNode;
import com.ventry.Ventry.domain.hiking.PathDifficulty;

import java.math.BigDecimal;

@RelationshipProperties
@Data
@NoArgsConstructor
public class PathRelationship {

    @Id
    @GeneratedValue
    private Long id; //neo4j auto gen relationship ids
    private String pathId; //business id
    private PathDifficulty difficulty; //easy, medium, hard, expert
    private Double distance;
    private Integer elevationGain;
    private Integer estimatedMinutes;
    private String surfaceType;

    @TargetNode
    private WaypointNode targetWaypoint;

    public PathRelationship(String pathId, PathDifficulty difficulty, Double distance, Integer elevationGain, Integer estimatedMinutes, String surfaceType, WaypointNode targetWaypoint) {
        this.pathId = pathId;
        this.difficulty = difficulty;
        this.distance = distance;
        this.elevationGain = elevationGain;
        this.estimatedMinutes = estimatedMinutes;
        this.surfaceType = surfaceType;
        this.targetWaypoint = targetWaypoint;
    }
}
