package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.LiveLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LiveLocationRepository extends JpaRepository<LiveLocation, Integer> {
    List<LiveLocation> findByAssignmentIdOrderByRecordedAtDesc(Integer assignmentId);
}