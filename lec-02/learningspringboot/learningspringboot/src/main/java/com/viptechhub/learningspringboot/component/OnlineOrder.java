package com.viptechhub.learningspringboot.component;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
@Qualifier("online-order")
public class OnlineOrder implements OrderInterface {

	public OnlineOrder() {
		System.out.println("Online order initialized");
	}
	
}
