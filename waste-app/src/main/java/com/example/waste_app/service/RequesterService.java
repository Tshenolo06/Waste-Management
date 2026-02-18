package com.example.waste_app.service;

import java.util.List;

import com.example.waste_app.dto.RequesterDto;
import com.example.waste_app.entities.Requester;

public interface RequesterService {

	RequesterDto createRequest(RequesterDto requesterDto);

	RequesterDto getRequestById(Long id);

	void deleteRequest(Long id);

	RequesterDto assignDriver(Long requesterId, Long driverId);

}
