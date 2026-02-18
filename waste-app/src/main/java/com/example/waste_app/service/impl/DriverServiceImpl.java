package com.example.waste_app.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.waste_app.entities.Driver;
import com.example.waste_app.repository.DriverRepository;
import com.example.waste_app.service.DriverService;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class DriverServiceImpl implements DriverService{
	
	 @PersistenceContext
	  private EntityManager entityManager;
	
	private DriverRepository driverRepository;
	
	public DriverServiceImpl(DriverRepository driverRepository) {
		
		this.driverRepository = driverRepository;
		
	}

	@Override
	public List<Driver> getAllDriver() {
		// TODO Auto-generated method stub
		return entityManager.createQuery("SELECT d FROM Driver d", Driver.class)
                .getResultList();
	}

	@Override
	public Driver DriverById(Long id) {
		
		
		return driverRepository.findById(id).orElse(null);
	}

}
