package com.learnngspringboot.practicespringboot_3.controller;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learnngspringboot.practicespringboot_3.hateoas.UserResponse;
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
	
//	HATEOAS
	@PostMapping("/addUser")
    public ResponseEntity<UserResponse> addUser() {

        UserResponse response = service.getUserHATEOAS();

        Link verifyLink =
            WebMvcLinkBuilder.linkTo(UserController.class)
                .slash("sms-verify-finish")
                .slash(response.getUserID())
                .withRel("verify")
                .withType("POST");

        response.addLink(verifyLink);

        return new ResponseEntity<>(
            response, HttpStatus.OK
        );
	}
}

