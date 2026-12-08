package com.viptechhub.learningspringboot.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//Circular dependency
@Component
public class Invoice {
	
//	@Autowired
	Order2 order;
	
	public Invoice() {
		System.out.println("Invoice initialised");
	}
	
	public void setOrder(Order2 order) {
		this.order = order;
	}
	
}
