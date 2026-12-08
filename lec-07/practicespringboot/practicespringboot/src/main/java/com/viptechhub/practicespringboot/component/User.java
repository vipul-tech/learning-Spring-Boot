package com.viptechhub.practicespringboot.component;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

//@Component
public class User {
	
	public User() {
		System.out.println("user initialization");
	}
	
	@PostConstruct
	public void init() {
		System.out.println("User object hashcode " + this.hashCode());
	}

}
