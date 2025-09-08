package com.pms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pms.entity.Product;
import com.pms.service.ProductService;
import com.pms.util.ResponseStructure;

@RequestMapping("product")
@RestController
public class ProductController {

	@Autowired
	ProductService service;
	
	
	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Product>> createProduct(@RequestBody Product p) {
		return service.createProduct(p);
	}


	@DeleteMapping("/deleteidp/{id}")
	public String deleteById(@PathVariable int id) {
		return service.deleteById(id);
	}
	
	@GetMapping("/get")
	public List<Product> findAll() {
		return service.findAll();
	}
	
	
}
