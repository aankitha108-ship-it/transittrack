package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.RouteStop;
import com.transittrack.transittrack.repository.RouteStopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/route-stops")
public class RouteStopController {

    @Autowired
    private RouteStopRepository routeStopRepository;

    @GetMapping
    public List<RouteStop> getAllRouteStops() {
        return routeStopRepository.findAll();
    }
    @PostMapping
    public RouteStop createRouteStop(@RequestBody RouteStop routeStop) {
        return routeStopRepository.save(routeStop);
    }
    @DeleteMapping("/{id}")
    public void deleteRouteStop(@PathVariable Integer id) {
        routeStopRepository.deleteById(id);
    }
}