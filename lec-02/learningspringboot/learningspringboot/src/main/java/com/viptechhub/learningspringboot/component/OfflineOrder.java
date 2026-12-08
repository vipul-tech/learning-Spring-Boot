package com.viptechhub.learningspringboot.component;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
@Lazy
public class OfflineOrder implements OrderInterface{
	
	public OfflineOrder() {
		System.out.println("Offline order initialized");
	}

}
