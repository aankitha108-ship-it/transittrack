package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.LiveLocation;
import com.transittrack.transittrack.repository.LiveLocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/live-locations")
public class LiveLocationController {

    @Autowired
    private LiveLocationRepository liveLocationRepository;

    @GetMapping
    public List<LiveLocation> getAllLiveLocations() {
        return liveLocationRepository.findAll();
    }

    @PostMapping
    public LiveLocation createLiveLocation(@RequestBody LiveLocation liveLocation) {
        liveLocation.setRecordedAt(java.time.LocalDateTime.now());
        return liveLocationRepository.save(liveLocation);
    }
    @GetMapping("/latest/{assignmentId}")
    public LiveLocation getLatestLocation(@PathVariable Integer assignmentId) {

        List<LiveLocation> allLocations = liveLocationRepository.findAll();

        LiveLocation latestDriverLocation = null;
        LiveLocation latestConductorLocation = null;

        for (LiveLocation location : allLocations) {
            if (location.getAssignmentId().equals(assignmentId)) {

                if (location.getSource().equals("driver")) {
                    if (latestDriverLocation == null || location.getRecordedAt().isAfter(latestDriverLocation.getRecordedAt())) {
                        latestDriverLocation = location;
                    }
                }

                if (location.getSource().equals("conductor")) {
                    if (latestConductorLocation == null || location.getRecordedAt().isAfter(latestConductorLocation.getRecordedAt())) {
                        latestConductorLocation = location;
                    }
                }
            }
        }

        // Fallback logic: prefer driver's location if it's recent (within last 2 minutes)
        if (latestDriverLocation != null) {
            long secondsSinceDriverUpdate = java.time.Duration.between(latestDriverLocation.getRecordedAt(), java.time.LocalDateTime.now()).getSeconds();
            if (secondsSinceDriverUpdate <= 120) {
                return latestDriverLocation;
            }
        }

        // If driver's location is stale or missing, fall back to conductor's
        if (latestConductorLocation != null) {
            return latestConductorLocation;
        }

        // Nothing found at all
        return null;
    }
    @GetMapping("/server-time")
    public String getServerTime() {
        return java.time.LocalDateTime.now().toString();
    }
}