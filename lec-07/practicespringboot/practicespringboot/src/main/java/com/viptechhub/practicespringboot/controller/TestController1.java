package com.viptechhub.practicespringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot.component.User;

import jakarta.annotation.PostConstruct;

//@RestController
@RequestMapping("/api")
public class TestController1 {

	@Autowired
	User user;
	
	public TestController1() {
		System.out.println("TestController1 instance initialization");
	}
	
	@PostConstruct
	public void init() {
		System.out.println("TestController1 object hashcode : " + this.hashCode() + 
				" user object hashcode : " + user.hashCode());
	}
	
	@GetMapping("/fetchUser")
	public ResponseEntity<String> getUserDetails(){
		System.out.println("fetchUser api invoked");
		return ResponseEntity.status(HttpStatus.OK).body("");
	}
	
}
