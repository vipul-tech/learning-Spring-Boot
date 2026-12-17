package com.example.practicespringboot4.firstlevelcache;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
public class UserController {

	UserService service;

	public UserController(UserService service) {
		this.service = service;
	}
	
	@GetMapping("/test-jpa")
	public UserDetails getUser() {
		UserDetails user = new UserDetails("Abhishek Kumar", "abhishek123@gmail.com");
		service.saveUser(user);
		UserDetails output = service.getUser(1L);
		return output;
	}
	
	@GetMapping("/read-jpa")
	public UserDetails getUser2() {
		UserDetails output = service.getUser(1L);
		return output;
	}
	
}
