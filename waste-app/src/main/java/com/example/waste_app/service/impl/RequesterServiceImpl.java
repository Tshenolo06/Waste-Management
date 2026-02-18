package com.example.waste_app.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.waste_app.dto.RequesterDto;
import com.example.waste_app.entities.Driver;
import com.example.waste_app.entities.Requester;
import com.example.waste_app.mapper.RequesterMapper;
import com.example.waste_app.repository.DriverRepository;
import com.example.waste_app.repository.RequesterRepository;
import com.example.waste_app.service.RequesterService;

@Service
public class RequesterServiceImpl implements RequesterService {

	@Autowired
	private RequesterRepository requesterRepository;
	@Autowired
	private DriverRepository driverRepository;

	@Override
	public RequesterDto createRequest(RequesterDto requesterDto) {

		Requester request = RequesterMapper.mapToRequester(requesterDto);
		Requester savedRequest = requesterRepository.save(request);
		return RequesterMapper.mapToRequesterDto(savedRequest);
	}

	@Override
	public RequesterDto getRequestById(Long id) {

		Requester request = requesterRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User does not exists"));
		return RequesterMapper.mapToRequesterDto(request);
	}

	@Override
	public void deleteRequest(Long id) {

		Requester request = requesterRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User does not exists"));

		requesterRepository.deleteById(id);
	}

	@Transactional
	public RequesterDto assignDriver(Long requesterId, Long driverId) {
		Requester requester = requesterRepository.findById(requesterId)
				.orElseThrow(() -> new RuntimeException("Delivery not found"));
		Driver driver = driverRepository.findById(driverId).orElseThrow(() -> new RuntimeException("Driver not found"));

		if (!driver.isAvailable()) {
			throw new RuntimeException("Driver not available");
		}

		requester.setDriver(driver);
		requester.setStatus("ASSIGNED");
		Requester savedRequester = requesterRepository.save(requester);

		return RequesterMapper.mapToRequesterDto(savedRequester);
	}

}
