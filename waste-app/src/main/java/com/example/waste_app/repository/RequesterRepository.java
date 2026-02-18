package com.example.waste_app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.waste_app.entities.Requester;



public interface RequesterRepository extends JpaRepository<Requester, Long>{
	List<Requester> findByStatus(String status);

}
