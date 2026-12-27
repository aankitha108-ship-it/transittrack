package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Integer> {
}