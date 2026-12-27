package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.Conductor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConductorRepository extends JpaRepository<Conductor, Integer> {
}