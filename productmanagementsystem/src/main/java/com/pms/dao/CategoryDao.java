package com.pms.dao;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pms.entity.Category;

import com.pms.repository.CategoryJpa;
import com.pms.repository.ProductJpa;


@Repository
public class CategoryDao {

	@Autowired
	CategoryJpa jpa;
	
	@Autowired
	ProductJpa pjpa;
	public Category createCategory( Category c) {
		// TODO Auto-generated method stub
		return jpa.save(c);
	}
	public String deleteById(int id) {
		// TODO Auto-generated method stub
	
		Optional<Category> opt = jpa.findById(id);
		if(opt.isPresent()){
			jpa.deleteById(id);
			 return "removed";
		}else {
			return null;
		}
	}

	
	
	
}
