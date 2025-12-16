package com.ventry.Ventry.domain.repository;

import com.ventry.Ventry.domain.hiking.HikingRoute;
import com.ventry.Ventry.domain.hiking.HikingRouteId;
import com.ventry.Ventry.domain.hiking.PathDifficulty;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HikingRouteRepository {
    List<HikingRoute> findAllRoutes();
    HikingRoute findRouteById(HikingRouteId id);
    List<HikingRoute> findRoutesByDifficulty(PathDifficulty difficulty);
    List<HikingRoute> findRoutesByRegion(String region);
    HikingRoute saveRoute(HikingRoute route);
}
