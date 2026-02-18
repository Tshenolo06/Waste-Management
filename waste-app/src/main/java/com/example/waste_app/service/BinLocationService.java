package com.example.waste_app.service;

import java.util.List;

import com.example.waste_app.entities.BinLocation;

public interface BinLocationService {
	
	// Business logic to find all bin locations
    public List<BinLocation> getAllLocations();

}
