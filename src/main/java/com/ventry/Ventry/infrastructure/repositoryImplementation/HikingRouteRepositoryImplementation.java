package com.ventry.Ventry.infrastructure.repositoryImplementation;


import com.ventry.Ventry.domain.hiking.*;
import com.ventry.Ventry.domain.repository.HikingRouteRepository;
import com.ventry.Ventry.infrastructure.neo4j.entity.HikingRouteNode;
import com.ventry.Ventry.infrastructure.neo4j.entity.PathRelationship;
import com.ventry.Ventry.infrastructure.neo4j.entity.WaypointNode;
import com.ventry.Ventry.infrastructure.neo4j.mapper.HikingRouteEntityMapper;
import com.ventry.Ventry.infrastructure.neo4j.repository.Neo4jHikingRouteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class HikingRouteRepositoryImplementation implements HikingRouteRepository {

    @Autowired
    private Neo4jHikingRouteRepository neo4jRepository;

    @Autowired
    @Qualifier("hikingRouteEntityMapperImpl")
    private HikingRouteEntityMapper mapper;

    private static final Logger logger = LoggerFactory.getLogger(HikingRouteRepositoryImplementation.class);

    @Override
    public List<HikingRoute> findAllRoutes() {
        logger.info("Calling neo4jRepository.findAllRoutesWithDetails()...");
        List<HikingRouteNode> entities = neo4jRepository.findAll();
        logger.info("Found {} route entities from Neo4j", entities.size());

        if (!entities.isEmpty()) {
            entities.forEach(entity -> {
                logger.info("Route: {}, Waypoints: {}",
                        entity.getName(),
                        entity.getWaypoints() != null ? entity.getWaypoints().size() : "NULL");
            });
        }

        List<HikingRoute> filtered = entities.stream()
                .filter(entity -> entity != null && entity.getWaypoints() != null && !entity.getWaypoints().isEmpty())
                .map(mapper::toDomain)
                .collect(Collectors.toList());

        logger.info("After filtering: {} routes", filtered.size());
        return filtered;
    }

    @Override
    public HikingRoute findRouteById(HikingRouteId id) {
        return neo4jRepository.findRouteWithDetails(id.value())
                .map(mapper::toDomain)
                .orElse(createEmptyRoute()); //return empty route with ID "empty"
    }

    @Override
    public List<HikingRoute> findRoutesByDifficulty(PathDifficulty difficulty) {
        List<HikingRouteNode> entities = neo4jRepository.findByDifficulty(difficulty.name());
        return entities.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<HikingRoute> findRoutesByRegion(String region) {
        List<HikingRouteNode> entities = neo4jRepository.findByRegion(region);
        return entities.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public HikingRoute saveRoute(HikingRoute route) {
        // Step 1: Create route entity
        HikingRouteNode routeEntity = new HikingRouteNode();
        routeEntity.setId(route.getId().value());
        routeEntity.setName(route.getName());
        routeEntity.setDescription(route.getDescription());
        routeEntity.setRegion(route.getRegion());
        routeEntity.setTotalDistance(route.getTotalDistance());
        routeEntity.setTotalElevation(route.getTotalElevation());
        routeEntity.setOverallDifficulty(route.getOverallDifficulty().name());

        // Step 2: Create waypoint entities
        List<WaypointNode> waypointEntities = new ArrayList<>();
        Map<String, WaypointNode> waypointMap = new HashMap<>();

        for (HikingNode node : route.getNodes()) {
            WaypointNode waypointEntity = new WaypointNode();
            waypointEntity.setId(node.getId());
            waypointEntity.setName(node.getName());

            waypointEntity.setLatitude(node.getLatitude());

            waypointEntity.setLongitude(node.getLongitude());

            waypointEntity.setAltitude(node.getAltitude());
            waypointEntity.setDescription(node.getDescription());
            waypointEntity.setNodeType(node.getNodeType().name());
            waypointEntity.setConnections(new ArrayList<>());

            waypointEntities.add(waypointEntity);
            waypointMap.put(node.getId(), waypointEntity);
        }

        // Step 3: Create path relationships
        for (HikingPath path : route.getPaths()) {
            WaypointNode startWaypoint = waypointMap.get(path.getStartNodeId());
            WaypointNode targetWaypoint = waypointMap.get(path.getEndNodeId());

            if (startWaypoint != null && targetWaypoint != null) {
                PathRelationship pathEntity = new PathRelationship();
                pathEntity.setPathId(path.getId());
                pathEntity.setDifficulty(path.getDifficulty().name());

                pathEntity.setDistance(path.getDistance());
                pathEntity.setElevationGain(path.getElevationGain());
                pathEntity.setEstimatedMinutes(path.getEstimatedMinutes());

                pathEntity.setSurfaceType(path.getSurfaceType());

                pathEntity.setTargetWaypoint(targetWaypoint);


                startWaypoint.getConnections().add(pathEntity);
            }
        }

        // Step 4: Set waypoints on route
        routeEntity.setWaypoints(waypointEntities);

        // Step 5: Save to Neo4j
        neo4jRepository.save(routeEntity);

        logger.info("Saved route: {} with {} waypoints and {} paths", route.getName(), route.getNodes().size(), route.getPaths().size());

        return route;
    }

    //create empty HikingRoute for "not found" scenarios
    private HikingRoute createEmptyRoute() {
        // Create a dummy node to satisfy validation
        HikingNode dummyNode = new HikingNode(
                "dummy",
                "Not Found",
                0.0,
                0.0,
                0,
                "Route not found",
                HikingNode.NodeType.WAYPOINT
        );

        return new HikingRoute(
                HikingRouteId.of("empty"),
                "Not Found",
                "",
                "",
                List.of(dummyNode),
                List.of(),
                0,
                0
        );
    }
}
