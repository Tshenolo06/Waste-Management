package com.example.waste_app.service;

import java.util.List;

import com.example.waste_app.entities.Driver;




public interface DriverService {
	
	List<Driver> getAllDriver();
	Driver DriverById(Long id);

}
