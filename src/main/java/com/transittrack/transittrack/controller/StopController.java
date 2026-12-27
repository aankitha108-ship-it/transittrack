package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.Stop;
import com.transittrack.transittrack.repository.StopRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stops")
public class StopController {

    @Autowired
    private StopRepository stopRepository;

    @GetMapping
    public List<Stop> getAllStops() {
        return stopRepository.findAll();
    }
    @PostMapping
    public Stop createStop(@RequestBody Stop stop) {
        return stopRepository.save(stop);
    }
    @DeleteMapping("/{id}")
    public void deleteStop(@PathVariable Integer id) {
        stopRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Stop updateStop(@PathVariable Integer id, @RequestBody Stop updatedStop) {
        updatedStop.setStopId(id);
        return stopRepository.save(updatedStop);
    }
}