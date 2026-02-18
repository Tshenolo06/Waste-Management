package com.example.waste_app.dto;

import java.time.LocalDateTime;

import com.example.waste_app.entities.Driver;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class RequesterDto {
	
	private Long id;
	private String requestername;
	private String email;
	private String status;
	private LocalDateTime requestedTime;
	private Driver driver;

}
