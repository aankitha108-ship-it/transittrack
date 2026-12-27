package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.Conductor;
import com.transittrack.transittrack.repository.ConductorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/conductors")
public class ConductorController {

    @Autowired
    private ConductorRepository conductorRepository;

    @GetMapping
    public List<Conductor> getAllConductors() {
        return conductorRepository.findAll();
    }
    @PostMapping
    public Conductor createConductor(@RequestBody Conductor conductor) {
        return conductorRepository.save(conductor);
    }
    @DeleteMapping("/{id}")
    public void deleteConductor(@PathVariable Integer id) {
        conductorRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Conductor updateConductor(@PathVariable Integer id, @RequestBody Conductor updatedConductor) {
        updatedConductor.setConductorId(id);
        return conductorRepository.save(updatedConductor);
    }
}