package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.dto.LocationRequest;
import com.transittrack.transittrack.model.Stop;
import com.transittrack.transittrack.repository.StopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/nearest-stop")
public class NearestStopController {

    @Autowired
    private StopRepository stopRepository;

    @PostMapping
    public Stop findNearestStop(@RequestBody LocationRequest locationRequest) {

        double userLat = locationRequest.getLatitude();
        double userLon = locationRequest.getLongitude();

        List<Stop> allStops = stopRepository.findAll();

        Stop nearestStop = null;
        double smallestDistance = Double.MAX_VALUE;

        for (Stop stop : allStops) {
            double stopLat = stop.getLatitude().doubleValue();
            double stopLon = stop.getLongitude().doubleValue();

            double distance = calculateDistance(userLat, userLon, stopLat, stopLon);

            if (distance < smallestDistance) {
                smallestDistance = distance;
                nearestStop = stop;
            }
        }

        return nearestStop;
    }

    // Haversine formula - calculates distance in kilometers between two GPS points
    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS_KM = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }
}