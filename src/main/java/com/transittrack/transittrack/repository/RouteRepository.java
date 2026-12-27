package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RouteRepository extends JpaRepository<Route, Integer> {
}