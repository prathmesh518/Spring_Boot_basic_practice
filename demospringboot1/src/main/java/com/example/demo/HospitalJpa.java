package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalJpa extends JpaRepository<Hospital, Integer> {

	public List<Hospital> findByNameAndLoction(String name,String loction);
	
	
}
