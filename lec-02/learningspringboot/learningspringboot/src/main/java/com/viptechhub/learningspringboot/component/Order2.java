package com.viptechhub.learningspringboot.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

//Circular dependency
@Component
public class Order2 {
	
	@Autowired
//	@Lazy
	Invoice invoice;
	
	public Order2() {
		System.out.println("Order2 initialised");
	}

	@PostConstruct
	public void initialize() {
		invoice.setOrder(this);
	}
}
