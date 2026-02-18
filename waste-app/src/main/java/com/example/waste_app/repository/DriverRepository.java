package com.example.waste_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.waste_app.entities.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {
   
}