package com.viptechhub.practicespringboot_2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot_2.service.UserService;

//@RestController
@RequestMapping("/api")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@GetMapping("/getUser")
	public String getUserMethod() {
		System.out.println("inside getUserMethod : " + Thread.currentThread().getName());
		userService.asyncMethodTest();
		return "async method";
	}

}
