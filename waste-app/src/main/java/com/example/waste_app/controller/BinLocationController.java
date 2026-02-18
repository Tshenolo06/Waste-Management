package com.example.waste_app.controller;

import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.waste_app.entities.BinLocation;
import com.example.waste_app.repository.BinLocationRepository;
import com.example.waste_app.service.BinLocationService;



@RestController
@RequestMapping("/api/bins")
public class BinLocationController {
	
	private BinLocationRepository binLocationRepository;
	
	public BinLocationController(BinLocationService binLocationService) {
		
		this.binLocationRepository = binLocationRepository;
		
		
	}
	
	@GetMapping
	public List<BinLocation> getNearbyBins(@RequestParam double userLat, @RequestParam double userLon, @RequestParam double radius) {
		
		return  binLocationRepository.findAll().stream()
                .filter(bin -> calculateDistance(userLat, userLon, bin.getLatitude(), bin.getLongitude()) <= radius)
                .toList();
	}
	
	 private double calculateDistance(double userLat, double userLon, double binLat, double binLon) {
	        // A simple distance calculation logic
	        final int R = 6371; // Radius of the earth
	        double latDistance = Math.toRadians(binLat - userLat);
	        double lonDistance = Math.toRadians(binLon - userLon);
	        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
	                + Math.cos(Math.toRadians(userLat)) * Math.cos(Math.toRadians(binLat))
	                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
	        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
	        return R * c * 1000; // convert to meters
	    }

}
