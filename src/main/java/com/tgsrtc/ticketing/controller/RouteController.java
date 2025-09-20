package com.tgsrtc.ticketing.controller;

import com.tgsrtc.ticketing.entity.Route;
import com.tgsrtc.ticketing.entity.Stop;
import com.tgsrtc.ticketing.repository.RouteRepository;
import com.tgsrtc.ticketing.repository.StopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
@CrossOrigin(origins = "http://localhost:3000")
public class RouteController {
    @Autowired
    private RouteRepository routeRepository;
    @Autowired
    private StopRepository stopRepository;

    @GetMapping
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }

    @GetMapping("/{id}/stops")
    public List<Stop> getStopsForRoute(@PathVariable Long id) {
        return stopRepository.findByRouteIdOrderByStopOrderAsc(id);
    }
}
