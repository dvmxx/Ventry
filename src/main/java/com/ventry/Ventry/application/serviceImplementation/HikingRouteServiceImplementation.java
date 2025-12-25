package com.ventry.Ventry.application.serviceImplementation;

import com.ventry.Ventry.application.dto.hiking.HikingRouteDTO;
import com.ventry.Ventry.application.exception.HikingRouteNotFoundException;
import com.ventry.Ventry.application.mapper.HikingRouteDtoMapper;
import com.ventry.Ventry.application.service.HikingRouteService;
import com.ventry.Ventry.domain.hiking.HikingRoute;
import com.ventry.Ventry.domain.hiking.HikingRouteId;
import com.ventry.Ventry.domain.hiking.PathDifficulty;
import com.ventry.Ventry.domain.repository.HikingRouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional("neo4jTransactionManager")
public class HikingRouteServiceImplementation implements HikingRouteService {

    @Autowired
    private HikingRouteRepository hikingRouteRepository;

    @Autowired
    private HikingRouteDtoMapper mapper;

    @Override
    public List<HikingRouteDTO> getAllRoutes() {
        List<HikingRoute> routes = hikingRouteRepository.findAllRoutes();

        return routes.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public HikingRouteDTO getRouteById(String id)
    {
        HikingRoute route = hikingRouteRepository.findRouteById(HikingRouteId.of(id));

        if (route.getId() == null) {
            throw new HikingRouteNotFoundException("Hiking route with ID " + id + " not found");
        }

        return mapper.toDto(route);
    }

    @Override
    public List<HikingRouteDTO>
    getRoutesByDifficulty(PathDifficulty difficulty) {
        List<HikingRoute> routes = hikingRouteRepository.findRoutesByDifficulty(difficulty);
        return routes.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<HikingRouteDTO>
    getRoutesByRegion(String region) {
        List<HikingRoute> routes = hikingRouteRepository.findRoutesByRegion(region);
        return routes.stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public HikingRouteDTO
    createRoute(HikingRouteDTO routeDTO) {
        HikingRoute route = mapper.toDomain(routeDTO);
        HikingRoute savedRoute = hikingRouteRepository.saveRoute(route);
        return mapper.toDto(savedRoute);
    }
}
