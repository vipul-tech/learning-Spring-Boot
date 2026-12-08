package com.viptechhub.learningspringboot.component;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Product {
	
	public Product() {
		System.out.println("Lazy : Initialising Product");
	}
}
