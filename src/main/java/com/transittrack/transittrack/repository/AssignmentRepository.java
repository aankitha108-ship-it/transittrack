package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssignmentRepository extends JpaRepository<Assignment, Integer> {
}