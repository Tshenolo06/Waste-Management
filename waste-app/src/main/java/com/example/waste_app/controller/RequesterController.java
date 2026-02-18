package com.example.waste_app.controller;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.waste_app.dto.RequesterDto;

import com.example.waste_app.service.RequesterService;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "http://localhost:4200") // Crucial for handling CORS between Angular (port 4200) and Spring Boot (port 8080)
public class RequesterController {

	private RequesterService requesterService;

	public RequesterController(RequesterService requesterService) {

		this.requesterService = requesterService;

	}

	@PostMapping
	public ResponseEntity<RequesterDto> createRequest(@RequestBody RequesterDto requesterDto) {

		requesterDto.setRequestedTime(LocalDateTime.now());
		requesterDto.setStatus("requested");
		requesterService.createRequest(requesterDto);

		return new ResponseEntity<>(requesterService.createRequest(requesterDto), HttpStatus.CREATED);

	}

	@GetMapping("/{id}")
	public ResponseEntity<RequesterDto> getRequestById(@PathVariable Long id) {
		RequesterDto requesterDto = requesterService.getRequestById(id);
		return ResponseEntity.ok(requesterDto);
	}

	@PutMapping("/{requesterId}/assign/{driverId}")
	public ResponseEntity<RequesterDto> assignDriver(@PathVariable Long requesterId, @PathVariable Long driverId) {
		return ResponseEntity.ok(requesterService.assignDriver(requesterId, driverId));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
		requesterService.deleteRequest(id);
		return ResponseEntity.ok("Request is deleted successfully!");
	}

}
