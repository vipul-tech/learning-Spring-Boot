package com.viptechhub.practicespringboot.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
@RequestMapping("/api")
public class User5 {
	
	@Autowired
	Order order;
	
	@PostMapping("/createOrder")
	public ResponseEntity<String> createOrder(){
		order.createOrder();
		return ResponseEntity.ok("");
	}
	
}
