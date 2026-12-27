package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.RouteStop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteStopRepository extends JpaRepository<RouteStop, Integer> {
}