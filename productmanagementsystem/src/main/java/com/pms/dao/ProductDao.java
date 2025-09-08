package com.pms.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pms.entity.Product;
import com.pms.repository.ProductJpa;

@Repository
public class ProductDao {

	@Autowired
	ProductJpa jpa;

	public Product createProduct(Product p) {
		// TODO Auto-generated method stub
		 return jpa.save(p);
		 
	}

	public String deleteById(int id) {
		// TODO Auto-generated method stub
	
		Optional<Product> opt = jpa.findById(id);
		if(opt.isPresent()){
			jpa.deleteById(id);
			return "removed";
		}else {
			return null;
		}
	}

	public List<Product> findAll() {
		// TODO Auto-generated method stub
		return jpa.findAll();
	}
}
