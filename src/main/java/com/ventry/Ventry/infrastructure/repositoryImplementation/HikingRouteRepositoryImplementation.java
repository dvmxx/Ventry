package com.ventry.Ventry.infrastructure.repositoryImplementation;


import com.ventry.Ventry.domain.hiking.HikingNode;
import com.ventry.Ventry.domain.hiking.HikingRoute;
import com.ventry.Ventry.domain.hiking.HikingRouteId;
import com.ventry.Ventry.domain.hiking.PathDifficulty;
import com.ventry.Ventry.domain.repository.HikingRouteRepository;
import com.ventry.Ventry.infrastructure.neo4j.entity.HikingRouteNode;
import com.ventry.Ventry.infrastructure.neo4j.mapper.HikingRouteEntityMapper;
import com.ventry.Ventry.infrastructure.neo4j.repository.Neo4jHikingRouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class HikingRouteRepositoryImplementation implements HikingRouteRepository {

    @Autowired
    private Neo4jHikingRouteRepository neo4jRepository;

    @Autowired
    private HikingRouteEntityMapper mapper;

    @Override
    public List<HikingRoute> findAllRoutes() {
        List<HikingRouteNode> entities = neo4jRepository.findAllRoutesWithDetails();
        return entities.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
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
        HikingRouteNode entity = mapper.toEntity(route);
        HikingRouteNode saved = neo4jRepository.save(entity);
        return mapper.toDomain(saved);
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
