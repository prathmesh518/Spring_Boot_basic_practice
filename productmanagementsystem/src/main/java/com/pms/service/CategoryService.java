package com.pms.service;

import java.time.LocalDateTime;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.pms.dao.CategoryDao;
import com.pms.entity.Category;

import com.pms.util.ResponseStructure;

@Service
public class CategoryService {

	@Autowired
	CategoryDao dao;
	
	public ResponseEntity<ResponseStructure<Category>> createCategory(Category c) {
		// TODO Auto-generated method stub
		dao.createCategory(c);
		ResponseStructure<Category> res=new ResponseStructure<Category>();
		res.setData(c);
		res.setMessage("Added");
		res.setStatuscode(HttpStatus.ACCEPTED.value());
		res.setLocaldatetime(LocalDateTime.now());
		ResponseEntity<ResponseStructure<Category>> re=new ResponseEntity<ResponseStructure<Category>>(res,HttpStatus.ACCEPTED);
		return re;
	}

	public String deleteById(int id) {
		// TODO Auto-generated method stub
		return dao.deleteById(id);
	}

	
	}

	

