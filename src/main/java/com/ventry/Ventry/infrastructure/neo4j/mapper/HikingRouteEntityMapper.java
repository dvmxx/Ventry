package com.ventry.Ventry.infrastructure.neo4j.mapper;

import com.ventry.Ventry.domain.hiking.*;
import com.ventry.Ventry.infrastructure.neo4j.entity.HikingRouteNode;
import com.ventry.Ventry.infrastructure.neo4j.entity.PathRelationship;
import com.ventry.Ventry.infrastructure.neo4j.entity.WaypointNode;
import com.ventry.Ventry.infrastructure.neo4j.entity.HikingRouteNode;
import com.ventry.Ventry.infrastructure.neo4j.entity.PathRelationship;
import com.ventry.Ventry.infrastructure.neo4j.entity.WaypointNode;
import org.mapstruct.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface HikingRouteEntityMapper {

    //HikingRoute domain to HikingRouteNode entity
    @Mapping(target = "id", source = "id.value")
    @Mapping(target = "overallDifficulty", source = "overallDifficulty", qualifiedByName = "difficultyToString")
    @Mapping(target = "waypoints", source = "nodes")
    HikingRouteNode toEntity(HikingRoute hikingRoute);

    //HikingNode domain to WaypointNode entity
    @Mapping(target = "nodeType", source = "nodeType", qualifiedByName = "nodeTypeToString")
    @Mapping(target = "connections", ignore = true)  // Handled separately
    WaypointNode toWaypointEntity(HikingNode node);

    //HikingPath domain to PathRelationship entity
    @Mapping(target = "id", ignore = true)  //Neo4j auto-generates
    @Mapping(target = "pathId", source = "id")
    @Mapping(target = "difficulty", source = "difficulty", qualifiedByName = "difficultyToString")
    @Mapping(target = "targetWaypoint", ignore = true) // Set programmatically
    PathRelationship toPathEntity(HikingPath path);

    //HikingRouteNode entity to HikingRoute domain
    @Mapping(target = "id", source = "id", qualifiedByName = "stringToRouteId")
    @Mapping(target = "overallDifficulty", source = "overallDifficulty", qualifiedByName = "stringToDifficulty")
    @Mapping(target = "nodes", source = "waypoints")
    @Mapping(target = "paths", expression = "java(extractPathsFromWaypoints(entity.getWaypoints()))")
    HikingRoute toDomain(HikingRouteNode entity);

    //WaypointNode entity to HikingNode domain
    @Mapping(target = "nodeType", source = "nodeType", qualifiedByName = "stringToNodeType")
    HikingNode toNodeDomain(WaypointNode waypoint);

    //PathRelationship entity to HikingPath domain
    @Mapping(target = "id", source = "pathId")
    @Mapping(target = "difficulty", source = "difficulty", qualifiedByName = "stringToDifficulty")
    @Mapping(target = "startNodeId", ignore = true)  // Set programmatically
    @Mapping(target = "endNodeId", source = "targetWaypoint.id")
    HikingPath toPathDomain(PathRelationship pathRel);


    //extract paths from waypoint connections
    default List<HikingPath>
    extractPathsFromWaypoints(List<WaypointNode> waypoints) {
        if (waypoints == null) return new ArrayList<>();

        return waypoints.stream()
                .flatMap(waypoint -> {
                    if (waypoint.getConnections() == null) return java.util.stream.Stream.empty();

                    return waypoint.getConnections().stream()
                                    .map(pathRel -> {
                                        HikingPath path = toPathDomain(pathRel);
                                        // Set start node ID manually
                                        return new HikingPath(
                                                path.getId(),
                                                waypoint.getId(),  //startNodeId
                                                path.getEndNodeId(),
                                                path.getDifficulty(),
                                                path.getDistance(),
                                                path.getElevationGain(),
                                                path.getEstimatedMinutes(),
                                                path.getSurfaceType()
                                        );
                                    });
                })
                .collect(Collectors.toList());
    }

    //mapping methods
    @Named("difficultyToString")
    default String difficultyToString(PathDifficulty difficulty) {
        return difficulty != null ? difficulty.name() : null;
    }

    @Named("stringToDifficulty")
    default PathDifficulty stringToDifficulty(String difficulty) {
        return difficulty != null ? PathDifficulty.valueOf(difficulty) : null;
    }

    @Named("nodeTypeToString")
    default String nodeTypeToString(HikingNode.NodeType nodeType) {
        return nodeType != null ? nodeType.name() : null;
    }

    @Named("stringToNodeType")
    default HikingNode.NodeType stringToNodeType(String nodeType) {
        return nodeType != null ? HikingNode.NodeType.valueOf(nodeType) : null;
    }

    @Named("stringToRouteId")
    default HikingRouteId stringToRouteId(String id) {
        return id != null ? HikingRouteId.of(id) : null;
    }
}