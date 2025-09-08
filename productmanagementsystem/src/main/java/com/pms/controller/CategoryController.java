package com.pms.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.pms.entity.Category;

import com.pms.service.CategoryService;
import com.pms.util.ResponseStructure;


@RequestMapping("/category")
@RestController
public class CategoryController {

	@Autowired
	CategoryService service;
	
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Category>> createCategory( @RequestBody Category c) {
		return service.createCategory(c);
	}
	

	@DeleteMapping("/deleteidc/{id}")
	public String deleteById(@PathVariable int id) {
		return service.deleteById(id);
		
	}
}
