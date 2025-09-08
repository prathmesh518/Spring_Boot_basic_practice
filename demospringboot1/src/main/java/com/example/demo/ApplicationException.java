package com.example.demo;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApplicationException {

//	@ExceptionHandler(IdNotPresent.class)
	public ResponseEntity<ResponseStructure<Hospital>> idNotPresent(IdNotPresent obj) {
		ResponseStructure<Hospital> res=new ResponseStructure();
		 res.setStatescode(HttpStatus.NOT_FOUND.value());
		 res.setLocaldatetime(LocalDateTime.now());
		 res.setMassage(obj.getMessage());
		 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.NOT_FOUND);
		 return re;
	}
}
