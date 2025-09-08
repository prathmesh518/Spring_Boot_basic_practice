package com.pms.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.pms.dao.ProductDao;
import com.pms.entity.Product;
import com.pms.util.ResponseStructure;

@Service
public class ProductService {

	@Autowired
	ProductDao dao;

	public ResponseEntity<ResponseStructure<Product>> createProduct(Product p) {
		// TODO Auto-generated method stub
		dao.createProduct(p);
		ResponseStructure<Product> res=new ResponseStructure<Product>();
		res.setData(p);
		res.setMessage("Added");
		res.setStatuscode(HttpStatus.ACCEPTED.value());
		res.setLocaldatetime(LocalDateTime.now());
		ResponseEntity<ResponseStructure<Product>> re=new ResponseEntity<ResponseStructure<Product>>(res,HttpStatus.ACCEPTED);
		return re;
	}

	public String deleteById(int id) {
		// TODO Auto-generated method stub
		return  dao.deleteById(id);
	}

	public List<Product> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

}

