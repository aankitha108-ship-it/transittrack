package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.dto.BusSearchResult;
import com.transittrack.transittrack.model.Assignment;
import com.transittrack.transittrack.model.RouteStop;
import com.transittrack.transittrack.model.Stop;
import com.transittrack.transittrack.repository.AssignmentRepository;
import com.transittrack.transittrack.repository.RouteStopRepository;
import com.transittrack.transittrack.repository.StopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/search")
public class RouteSearchController {
    private boolean isShiftCurrentlyActive(String shift) {
        java.time.LocalTime now = java.time.LocalTime.now();

        if (shift.equals("morning")) {
            return !now.isBefore(java.time.LocalTime.of(6, 0)) && now.isBefore(java.time.LocalTime.of(14, 0));
        } else if (shift.equals("evening")) {
            return !now.isBefore(java.time.LocalTime.of(14, 0)) && now.isBefore(java.time.LocalTime.of(22, 0));
        }
        return false;
    }
    @Autowired
    private RouteStopRepository routeStopRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private StopRepository stopRepository;

    @GetMapping("/buses")
    public List<BusSearchResult> findBusesBetweenStops(@RequestParam Integer fromStopId, @RequestParam Integer toStopId) {

        List<RouteStop> allRouteStops = routeStopRepository.findAll();
        List<Integer> matchingRouteIds = new ArrayList<>();

        List<Integer> allRouteIds = new ArrayList<>();
        for (RouteStop rs : allRouteStops) {
            if (!allRouteIds.contains(rs.getRouteId())) {
                allRouteIds.add(rs.getRouteId());
            }
        }

        for (Integer routeId : allRouteIds) {
            Integer fromStopOrder = null;
            Integer toStopOrder = null;

            for (RouteStop rs : allRouteStops) {
                if (rs.getRouteId().equals(routeId)) {
                    if (rs.getStopId().equals(fromStopId)) {
                        fromStopOrder = rs.getStopOrder();
                    }
                    if (rs.getStopId().equals(toStopId)) {
                        toStopOrder = rs.getStopOrder();
                    }
                }
            }

            if (fromStopOrder != null && toStopOrder != null && fromStopOrder < toStopOrder) {
                matchingRouteIds.add(routeId);
            }
        }

        List<Assignment> allAssignments = assignmentRepository.findAll();
        LocalDate today = LocalDate.now();

        List<BusSearchResult> results = new ArrayList<>();

        for (Assignment assignment : allAssignments) {
            boolean isTodayAndActiveShift = assignment.getAssignmentDate().equals(today)
                    && matchingRouteIds.contains(assignment.getRouteId())
                    && isShiftCurrentlyActive(assignment.getShift());

            if (isTodayAndActiveShift) {

                // Build the full ordered stop list for this assignment's route
                List<RouteStop> stopsForThisRoute = new ArrayList<>();
                for (RouteStop rs : allRouteStops) {
                    if (rs.getRouteId().equals(assignment.getRouteId())) {
                        stopsForThisRoute.add(rs);
                    }
                }

                // Sort by stop_order so the list is in the correct travel order
                stopsForThisRoute.sort(Comparator.comparing(RouteStop::getStopOrder));

                List<Stop> fullStopDetails = new ArrayList<>();
                for (RouteStop rs : stopsForThisRoute) {
                    Stop stop = stopRepository.findById(rs.getStopId()).orElse(null);
                    if (stop != null) {
                        fullStopDetails.add(stop);
                    }
                }

                results.add(new BusSearchResult(assignment, fullStopDetails));
            }
        }

        return results;
    }
    @Autowired
    private com.transittrack.transittrack.repository.RouteRepository routeRepository;

    @PostMapping("/create-reverse/{routeId}")
    public com.transittrack.transittrack.model.Route createReverseRoute(@PathVariable Integer routeId) {

        com.transittrack.transittrack.model.Route originalRoute = routeRepository.findById(routeId).orElse(null);
        if (originalRoute == null) {
            return null;
        }

        // Create the new reversed route
        com.transittrack.transittrack.model.Route reverseRoute = new com.transittrack.transittrack.model.Route();
        reverseRoute.setRouteName(originalRoute.getRouteName() + " - Return");
        reverseRoute.setSource(originalRoute.getDestination());
        reverseRoute.setDestination(originalRoute.getSource());
        com.transittrack.transittrack.model.Route savedReverseRoute = routeRepository.save(reverseRoute);

        // Copy and flip the stop order
        List<RouteStop> originalStops = routeStopRepository.findAll();
        List<RouteStop> stopsForThisRoute = new ArrayList<>();
        for (RouteStop rs : originalStops) {
            if (rs.getRouteId().equals(routeId)) {
                stopsForThisRoute.add(rs);
            }
        }

        int totalStops = stopsForThisRoute.size();

        for (RouteStop rs : stopsForThisRoute) {
            RouteStop newRouteStop = new RouteStop();
            newRouteStop.setRouteId(savedReverseRoute.getRouteId());
            newRouteStop.setStopId(rs.getStopId());
            // Flip the order: if original order was X out of totalStops, new order is (totalStops - X + 1)
            newRouteStop.setStopOrder(totalStops - rs.getStopOrder() + 1);
            routeStopRepository.save(newRouteStop);
        }

        return savedReverseRoute;
    }
}