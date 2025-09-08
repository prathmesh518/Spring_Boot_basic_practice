package com.example.demo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Repository
public class HospitalDao {

	@Autowired
	HospitalJpa jpa;

	public Hospital createHospital(Hospital h) {
		// TODO Auto-generated method stub
		return jpa.save(h);
		
		
	}

//	pageinjection
	
	public Page<Hospital> findAll(int page,int size) {
		// TODO Auto-generated method stub
		PageRequest pageble = PageRequest.of(page, size);
		return jpa.findAll(pageble);
	}

	public List<Hospital> findByNameAndLoction(String name, String loction) {
		// TODO Auto-generated method stub
		return jpa.findByNameAndLoction(name, loction);
		
		
	}
//  response structure
//	we use this to custom response
//	public ResponseStructure<Hospital> findById(int id) {
//		// TODO Auto-generated method stub
//		 Optional<Hospital> opt = jpa.findById(id);
//		 if(opt.isPresent()) {
//			Hospital h = opt.get();
//			ResponseStructure<Hospital> res=new ResponseStructure();
//			 res.setStatescode(HttpStatus.FOUND.value());
//			 res.setData(h);
//			 res.setLocaldatetime(LocalDateTime.now());
//			 res.setMassage("sucsses");
//			 return res;
//		 }else {
//				ResponseStructure<Hospital> res=new ResponseStructure();
//				 res.setStatescode(HttpStatus.NOT_FOUND.value());
//				 res.setLocaldatetime(LocalDateTime.now());
//				 res.setMassage("not found");
//				 return res;
//			
//		 }
//}
	
	
	
//	response Entity
//	we use for chang the server status
//	public ResponseEntity<ResponseStructure<Hospital>> findById(int id) {
//		// TODO Auto-generated method stub
//		 Optional<Hospital> opt = jpa.findById(id);
//		 if(opt.isPresent()) {
//			Hospital h = opt.get();
//			ResponseStructure<Hospital> res=new ResponseStructure();
//			 res.setStatescode(HttpStatus.FOUND.value());
//			 res.setData(h);
//			 res.setLocaldatetime(LocalDateTime.now());
//			 res.setMassage("sucsses");
//			 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.FOUND);
//			 return re;
//		 }else {
//				ResponseStructure<Hospital> res=new ResponseStructure();
//				 res.setStatescode(HttpStatus.NOT_FOUND.value());
//				 res.setLocaldatetime(LocalDateTime.now());
//				 res.setMassage("not found");
//				 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.NOT_FOUND);
//				 return re;
//			
//		 }
//}

	public ResponseEntity<ResponseStructure<Hospital>> deleteById(int id) {
		// TODO Auto-generated method stub
		 Optional<Hospital> opt = jpa.findById(id);
		 if(opt.isPresent()) {
			Hospital h = opt.get();
			jpa.deleteById(id);
			ResponseStructure<Hospital> res=new ResponseStructure();
			 res.setStatescode(HttpStatus.FOUND.value());
			 res.setData(h);
			 res.setLocaldatetime(LocalDateTime.now());
			 res.setMassage("sucsses removed");
			 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.FOUND);
			 return re;
		 }else {
				ResponseStructure<Hospital> res=new ResponseStructure();
				 res.setStatescode(HttpStatus.NOT_FOUND.value());
				 res.setLocaldatetime(LocalDateTime.now());
				 res.setMassage("not found and remove");
				 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.NOT_FOUND);
				 return re;
			
		 }
	}
	
	
//	public ResponseEntity<ResponseStructure<Hospital>> findById(int id) {
//		// TODO Auto-generated method stub
//		 Optional<Hospital> opt = jpa.findById(id);
//		 if(opt.isPresent()) {
//			Hospital h = opt.get();
//			ResponseStructure<Hospital> res=new ResponseStructure();
//			 res.setStatescode(HttpStatus.FOUND.value());
//			 res.setData(h);
//			 res.setLocaldatetime(LocalDateTime.now());
//			 res.setMassage("sucsses");
//			 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.FOUND);
//			 return re;
//		 }else {
////				ResponseStructure<Hospital> res=new ResponseStructure();
////				 res.setStatescode(HttpStatus.NOT_FOUND.value());
////				 res.setLocaldatetime(LocalDateTime.now());
////				 res.setMassage("not found");
////				 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.NOT_FOUND);
////				 return re;
//			 throw new IdNotPresent();
//			
//		 }
//}
//	we not write here beacuse it is local exception we create class of application exception and annoted with restcontrolleradvice
//	@ExceptionHandler(IdNotPresent.class)
//	public String idNotPresent(IdNotPresent obj) {
//		return obj.getMessage();
//	}
	
	public ResponseEntity<ResponseStructure<Hospital>> findById(int id) {
		// TODO Auto-generated method stub
		 Optional<Hospital> opt = jpa.findById(id);
		 if(opt.isPresent()) {
			Hospital h = opt.get();
			ResponseStructure<Hospital> res=new ResponseStructure();
			 res.setStatescode(HttpStatus.FOUND.value());
			 res.setData(h);
			 res.setLocaldatetime(LocalDateTime.now());
			 res.setMassage("sucsses");
			 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.FOUND);
			 return re;
		 }else {
//				ResponseStructure<Hospital> res=new ResponseStructure();
//				 res.setStatescode(HttpStatus.NOT_FOUND.value());
//				 res.setLocaldatetime(LocalDateTime.now());
//				 res.setMassage("not found");
//				 ResponseEntity<ResponseStructure<Hospital>> re=new ResponseEntity<ResponseStructure<Hospital>>(res,HttpStatus.NOT_FOUND);
//				 return re;
			 throw new IdNotPresent();
			
		 }
}
	
		
}
	

