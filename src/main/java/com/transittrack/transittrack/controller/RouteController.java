package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.Route;
import com.transittrack.transittrack.repository.RouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/routes")
public class RouteController {

    @Autowired
    private RouteRepository routeRepository;

    @GetMapping
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }
    @PostMapping
    public Route createRoute(@RequestBody Route route) {
        return routeRepository.save(route);
    }
    @DeleteMapping("/{id}")
    public void deleteRoute(@PathVariable Integer id) {
        routeRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Route updateRoute(@PathVariable Integer id, @RequestBody Route updatedRoute) {
        updatedRoute.setRouteId(id);
        return routeRepository.save(updatedRoute);
    }
    @GetMapping("/{id}")
    public Route getRouteById(@PathVariable Integer id) {
        return routeRepository.findById(id).orElse(null);
    }
}