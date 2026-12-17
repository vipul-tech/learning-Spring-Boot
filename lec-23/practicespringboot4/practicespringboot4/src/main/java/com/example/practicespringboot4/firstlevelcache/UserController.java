package com.example.practicespringboot4.firstlevelcache;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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
	
	@PostMapping(path ="/user")
	public UserDetails insertUser(@RequestBody UserDetails userDetails) {
		return service.saveUser2(userDetails);
	}
	
	@PutMapping(path ="/user/{id}")
	public UserDetails updateUser(@PathVariable Long id, @RequestBody UserDetails userDetails) {
		return service.updateUser(id, userDetails);
	}
	
	@GetMapping("/user/{id}")
	public UserDetails getUser3(@PathVariable Long id) {
		UserDetails output = service.getUser(id);
		return output;
	}
	
}
