package com.ventry.Ventry.application.service;

import com.ventry.Ventry.application.dto.hiking.HikingRouteDTO;
import com.ventry.Ventry.domain.hiking.PathDifficulty;

import java.util.List;

public interface HikingRouteService {
    List<HikingRouteDTO> getAllRoutes();
    HikingRouteDTO getRouteById(String id);
    List<HikingRouteDTO> getRoutesByDifficulty(PathDifficulty difficulty);
    List<HikingRouteDTO> getRoutesByRegion(String region);
    HikingRouteDTO createRoute(HikingRouteDTO routeDTO);
}
