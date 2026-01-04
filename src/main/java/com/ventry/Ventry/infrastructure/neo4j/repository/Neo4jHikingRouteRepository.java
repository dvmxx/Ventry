package com.ventry.Ventry.infrastructure.neo4j.repository;

import com.ventry.Ventry.domain.hiking.PathDifficulty;
import com.ventry.Ventry.infrastructure.neo4j.entity.HikingRouteNode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface Neo4jHikingRouteRepository extends Neo4jRepository<HikingRouteNode, String> {

    //find route with all its waypoints, returns complete graph
    @Query("MATCH (r:HikingRoute {id: $routeId}) " +
            "OPTIONAL MATCH (r)-[:HAS_WAYPOINT]->(w:Waypoint) " +
            "OPTIONAL MATCH(w)-[conn:CONNECTS_TO]->(target:Waypoint) " +
            "RETURN r, collect(w) as waypoints, collect(conn) as connections, collect(target) as targets")
    Optional<HikingRouteNode> findRouteWithDetails(@Param("routeId") String routeId);

    //basic info, find all routes
    @Query("MATCH (r:HikingRoute) RETURN r")
    List<HikingRouteNode> findAllBasicRoutes();

    //complete info, routes with wp + path
    @Query("MATCH (r:HikingRoute) " +
            "OPTIONAL MATCH (r)-[:HAS_WAYPOINT]->(w:Waypoint) " +
            "OPTIONAL MATCH(w)-[conn:CONNECTS_TO]->(target:Waypoint) " +
            "RETURN r, collect(w) as waypoints, collect(conn) as connections, collect(target) as targets")
    List<HikingRouteNode> findAllRoutesWithDetails();

    //routes by region
    @Query("MATCH (r:HikingRoute) WHERE r.region = $region RETURN r")
    List<HikingRouteNode> findByRegion(@Param("region") String region);

    //routes by difficulty
    @Query("MATCH (r:HikingRoute) WHERE r.overallDifficulty = $difficulty RETURN r")
    List<HikingRouteNode> findByDifficulty(@Param("difficulty") PathDifficulty difficulty);
}