package com.ventry.Ventry.presentation.rest;


import com.ventry.Ventry.application.dto.hiking.HikingRouteDTO;
import com.ventry.Ventry.application.service.HikingRouteService;
import com.ventry.Ventry.domain.hiking.PathDifficulty;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hiking-route")
public class HikingRouteRestController {

    @Autowired
    HikingRouteService hikingRouteService;

    @GetMapping("/list")
    public List<HikingRouteDTO> getAllRoutes() {
        return hikingRouteService.getAllRoutes();
    }

    @GetMapping("/{id}")
    public HikingRouteDTO getRouteById(@PathVariable String id) {
        return hikingRouteService.getRouteById(id);
    }

    @GetMapping("/difficulty/{difficulty}")
    public List<HikingRouteDTO> getRoutesByDifficulty(@PathVariable PathDifficulty difficulty) {
        return hikingRouteService.getRoutesByDifficulty(difficulty);
    }

    @PostMapping
    public ResponseEntity<HikingRouteDTO> createRoute(@Valid @RequestBody HikingRouteDTO routeDTO) {
        HikingRouteDTO created = hikingRouteService.createRoute(routeDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
