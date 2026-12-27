package com.transittrack.transittrack.controller;

import com.transittrack.transittrack.dto.LoginRequest;
import com.transittrack.transittrack.dto.LoginResponse;
import com.transittrack.transittrack.model.Driver;
import com.transittrack.transittrack.model.Conductor;
import com.transittrack.transittrack.model.Admin;
import com.transittrack.transittrack.repository.DriverRepository;
import com.transittrack.transittrack.repository.ConductorRepository;
import com.transittrack.transittrack.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private ConductorRepository conductorRepository;

    @Autowired
    private AdminRepository adminRepository;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {

        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();

        if (username == null || password == null) {
            return ResponseEntity.badRequest().build();
        }

        // Check admin table first
        List<Admin> admins = adminRepository.findAll();
        for (Admin admin : admins) {
            if (username.equals(admin.getUsername()) && password.equals(admin.getPassword())) {
                return ResponseEntity.ok(new LoginResponse("ADMIN", admin.getAdminId()));
            }
        }

        // Check driver table
        List<Driver> drivers = driverRepository.findAll();
        for (Driver driver : drivers) {
            if (username.equals(driver.getUsername()) && password.equals(driver.getPassword())) {
                return ResponseEntity.ok(new LoginResponse("DRIVER", driver.getDriverId()));
            }
        }

        // Check conductor table
        List<Conductor> conductors = conductorRepository.findAll();
        for (Conductor conductor : conductors) {
            if (username.equals(conductor.getUsername()) && password.equals(conductor.getPassword())) {
                return ResponseEntity.ok(new LoginResponse("CONDUCTOR", conductor.getConductorId()));
            }
        }

        return ResponseEntity.status(401).build();
    }
}