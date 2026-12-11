package com.learnngspringboot.practicespringboot_3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learnngspringboot.practicespringboot_3.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {
	
	private final UserService service;

	public UserController(UserService service) {
		this.service = service;
	}
	
//	Custom interceptor for requests before even reaching to specific Controller class.
	@GetMapping("/fetchUser")
	public String getUser() {
		service.getUser();
		return "sucessfully fetched user";
	}
	
//	Custom interceptor for requests after reaching to specific Controller class
	@PutMapping("/updateUser")
	public String updateUser() {
		service.updateUser();
		return "updated user sucessfully";
	}
	
}
