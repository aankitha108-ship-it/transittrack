package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.Bus;
import com.transittrack.transittrack.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    @Autowired
    private BusRepository busRepository;

    @GetMapping
    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }
    @PostMapping
    public Bus createBus(@RequestBody Bus bus) {
        return busRepository.save(bus);
    }
    @DeleteMapping("/{id}")
    public void deleteBus(@PathVariable Integer id) {
        busRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Bus updateBus(@PathVariable Integer id, @RequestBody Bus updatedBus) {
        updatedBus.setBusId(id);
        return busRepository.save(updatedBus);
    }
    @GetMapping("/{id}")
    public Bus getBusById(@PathVariable Integer id) {
        return busRepository.findById(id).orElse(null);
    }
}