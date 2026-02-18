package com.example.waste_app.scheduling;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


import com.example.waste_app.entities.Requester;
import com.example.waste_app.repository.RequesterRepository;

@Component
public class PickupScheduler {
	
	private RequesterRepository requesterRepository;
	private static final String SCHEDULED = "SCHEDULED";
	
	 public PickupScheduler(RequesterRepository requesterRepository) {
	        this.requesterRepository = requesterRepository;
	    }
	
	// This method will run every day at 10:00 AM
    @Scheduled(cron = "0 0 10 * * ?") 
    public void scheduleDailyPickups() {
        
    	List<Requester> dailyPickups = requesterRepository.findByStatus("PENDING");

    	dailyPickups.forEach(pickup -> pickup.setStatus("SCHEDULED"));
    	
    	requesterRepository.saveAll(dailyPickups);
    }

}


