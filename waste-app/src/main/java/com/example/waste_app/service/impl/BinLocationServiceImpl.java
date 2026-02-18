package com.example.waste_app.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.waste_app.entities.BinLocation;
import com.example.waste_app.repository.BinLocationRepository;
import com.example.waste_app.service.BinLocationService;



@Service
public class BinLocationServiceImpl implements BinLocationService{
	
	private BinLocationRepository binLocationRepository;
	
	public BinLocationServiceImpl(BinLocationRepository binLocationRepository) {
		
		this.binLocationRepository = binLocationRepository;
	}

	public List<BinLocation> getAllLocations() {
        return binLocationRepository.findAll();
    }

}
