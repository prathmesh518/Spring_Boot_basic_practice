package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HospitalController {

	@Autowired
	HospitalDao dao;
	
	@PostMapping("/create")
	public Hospital createHospital(@RequestBody Hospital h) {
		return dao.createHospital(h);
	}
	
//  pageIngection
	@GetMapping("/findall/{page}/{size}")
	public Page<Hospital> findAll(@PathVariable int page,@PathVariable int size) {
		return dao.findAll(page,size);
	}
	
	@GetMapping("/findnl")
	public List<Hospital> findByNameAndLoction(@RequestParam String name,@RequestParam String loction) {
		return dao.findByNameAndLoction(name,loction);
	}
	@GetMapping("/findid/{id}")
	public ResponseEntity<ResponseStructure<Hospital>> findById(@PathVariable int id) {
		return dao.findById(id);
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<ResponseStructure<Hospital>> deleteById(@PathVariable int id) {
		return dao.deleteById(id);
	}
}
