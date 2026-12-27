package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.Assignment;
import com.transittrack.transittrack.repository.AssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @GetMapping
    public List<Assignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }
    @PostMapping
    public ResponseEntity<?> createAssignment(@RequestBody Assignment assignment) {
        List<Assignment> allAssignments = assignmentRepository.findAll();

        for (Assignment existing : allAssignments) {
            boolean sameDateAndShift = existing.getAssignmentDate().equals(assignment.getAssignmentDate())
                    && existing.getShift().equals(assignment.getShift());

            if (sameDateAndShift) {
                if (existing.getDriverId().equals(assignment.getDriverId())) {
                    return ResponseEntity.status(409).body("This driver is already assigned to another route for this date and shift.");
                }
                if (existing.getConductorId().equals(assignment.getConductorId())) {
                    return ResponseEntity.status(409).body("This conductor is already assigned to another route for this date and shift.");
                }
            }
        }

        Assignment saved = assignmentRepository.save(assignment);
        return ResponseEntity.ok(saved);
    }
    @DeleteMapping("/{id}")
    public void deleteAssignment(@PathVariable Integer id) {
        assignmentRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> updateAssignment(@PathVariable Integer id, @RequestBody Assignment updatedAssignment) {
        List<Assignment> allAssignments = assignmentRepository.findAll();

        for (Assignment existing : allAssignments) {
            if (existing.getAssignmentId().equals(id)) continue;

            boolean sameDateAndShift = existing.getAssignmentDate().equals(updatedAssignment.getAssignmentDate())
                    && existing.getShift().equals(updatedAssignment.getShift());

            if (sameDateAndShift) {
                if (existing.getDriverId().equals(updatedAssignment.getDriverId())) {
                    return ResponseEntity.status(409).body("This driver is already assigned to another route for this date and shift.");
                }
                if (existing.getConductorId().equals(updatedAssignment.getConductorId())) {
                    return ResponseEntity.status(409).body("This conductor is already assigned to another route for this date and shift.");
                }
            }
        }

        updatedAssignment.setAssignmentId(id);
        Assignment saved = assignmentRepository.save(updatedAssignment);
        return ResponseEntity.ok(saved);
    }
    @GetMapping("/find")
    public Assignment findTodayAssignment(@RequestParam(required = false) Integer driverId,
                                          @RequestParam(required = false) Integer conductorId) {

        List<Assignment> allAssignments = assignmentRepository.findAll();
        java.time.LocalDate today = java.time.LocalDate.now();

        for (Assignment assignment : allAssignments) {
            if (assignment.getAssignmentDate().equals(today)) {
                if (driverId != null && assignment.getDriverId().equals(driverId)) {
                    return assignment;
                }
                if (conductorId != null && assignment.getConductorId().equals(conductorId)) {
                    return assignment;
                }
            }
        }

        return null;
    }
}