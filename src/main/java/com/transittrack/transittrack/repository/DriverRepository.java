package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverRepository extends JpaRepository<Driver, Integer> {
}