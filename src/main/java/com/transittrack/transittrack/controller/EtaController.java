package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.Assignment;
import com.transittrack.transittrack.model.LiveLocation;
import com.transittrack.transittrack.model.Stop;
import com.transittrack.transittrack.repository.AssignmentRepository;
import com.transittrack.transittrack.repository.LiveLocationRepository;
import com.transittrack.transittrack.repository.StopRepository;
import com.transittrack.transittrack.util.GeoUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/eta")
@CrossOrigin(origins = "*")
public class EtaController {

    // Assumed average speed since we have no live traffic data; used only to turn distance into minutes
    private static final double AVERAGE_BUS_SPEED_KMPH = 25.0;

    @Autowired
    private LiveLocationRepository liveLocationRepository;

    @Autowired
    private StopRepository stopRepository;

    @Autowired
    private AssignmentRepository assignmentRepository;

    @GetMapping
    public ResponseEntity<?> getEta(@RequestParam Integer assignmentId, @RequestParam Integer stopId) {

        Optional<Assignment> assignmentOpt = assignmentRepository.findById(assignmentId);
        if (assignmentOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Assignment not found"));
        }

        List<LiveLocation> locations = liveLocationRepository.findByAssignmentIdOrderByRecordedAtDesc(assignmentId);
        if (locations.isEmpty()) {
            return ResponseEntity.ok(Map.of("message", "No live location yet for this bus"));
        }
        LiveLocation latest = locations.get(0);

        Optional<Stop> stopOpt = stopRepository.findById(stopId);
        if (stopOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Stop not found"));
        }
        Stop stop = stopOpt.get();

        double distanceKm = GeoUtils.haversineDistanceKm(
                latest.getLatitude().doubleValue(),
                latest.getLongitude().doubleValue(),
                stop.getLatitude().doubleValue(),
                stop.getLongitude().doubleValue()
        );

        double etaMinutes = (distanceKm / AVERAGE_BUS_SPEED_KMPH) * 60.0;

        Map<String, Object> response = Map.of(
                "assignmentId", assignmentId,
                "stopId", stopId,
                "stopName", stop.getStopName(),
                "distanceKm", Math.round(distanceKm * 100.0) / 100.0,
                "etaMinutes", Math.round(etaMinutes),
                "lastUpdated", latest.getRecordedAt().toString()
        );

        return ResponseEntity.ok(response);
    }
}