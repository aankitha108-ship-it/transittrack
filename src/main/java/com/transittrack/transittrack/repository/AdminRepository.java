package com.transittrack.transittrack.repository;

import com.transittrack.transittrack.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Integer> {
}