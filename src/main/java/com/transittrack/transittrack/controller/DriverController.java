package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.model.Driver;
import com.transittrack.transittrack.repository.DriverRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    @Autowired
    private DriverRepository driverRepository;

    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    @PostMapping
    public Driver createDriver(@RequestBody Driver driver) {
        return driverRepository.save(driver);
    }
    @DeleteMapping("/{id}")
    public void deleteDriver(@PathVariable Integer id) {
        driverRepository.deleteById(id);
    }
    @PutMapping("/{id}")
    public Driver updateDriver(@PathVariable Integer id, @RequestBody Driver updatedDriver) {
        updatedDriver.setDriverId(id);
        return driverRepository.save(updatedDriver);
    }
}