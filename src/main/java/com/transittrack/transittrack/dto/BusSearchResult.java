package com.transittrack.transittrack.dto;

import com.transittrack.transittrack.model.Assignment;
import com.transittrack.transittrack.model.Stop;

import java.util.List;

public class BusSearchResult {

    private Assignment assignment;
    private List<Stop> stopsOnRoute;

    public BusSearchResult(Assignment assignment, List<Stop> stopsOnRoute) {
        this.assignment = assignment;
        this.stopsOnRoute = stopsOnRoute;
    }

    public Assignment getAssignment() {
        return assignment;
    }

    public void setAssignment(Assignment assignment) {
        this.assignment = assignment;
    }

    public List<Stop> getStopsOnRoute() {
        return stopsOnRoute;
    }

    public void setStopsOnRoute(List<Stop> stopsOnRoute) {
        this.stopsOnRoute = stopsOnRoute;
    }
}