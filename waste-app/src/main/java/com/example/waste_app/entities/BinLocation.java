package com.example.waste_app.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "binlocation")
@Entity
public class BinLocation {
		
		@Id
	 	@GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private String locationName;
	    private double latitude;
	    private double longitude;
	    private String wasteType; // e.g., Plastic, Paper, General
	    private int fillLevel; 

}
