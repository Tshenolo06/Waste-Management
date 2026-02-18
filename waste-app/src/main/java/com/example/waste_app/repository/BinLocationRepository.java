package com.example.waste_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.waste_app.entities.BinLocation;


public interface BinLocationRepository extends JpaRepository<BinLocation, Long>{

}
