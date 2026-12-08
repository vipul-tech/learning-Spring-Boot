package com.viptechhub.learningspringboot.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class Order {
	
//	Field Injection
//	@Autowired
	Product product;
	
	User user;
	
	@PostConstruct
	public void initialize() {
		System.out.println("Bean has been constructed and dependencies have been injected.");
	}
	
	@PreDestroy
	public void preDestroy() {
		System.out.println("Bean is about to destroy, in PreDestroy() method.");
	}
	
//	Constructor Injection, @Autowired annotation is not mandatory when only one constructor is present otherwise yes
	@Autowired
	public Order(Product product) {
		this.product = product;
		System.out.println("Initializing Order");
	}
	
//	@Autowired
	public Order(User user) {
		this.user = user;
		System.out.println("Initializing Order");
	}
	
//	Setter Injection
//	@Autowired
	public void setProductDependency(Product product) {
		this.product = product;
		System.out.println("Setter Injection");
	}

}
