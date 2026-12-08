package com.viptechhub.practicespringboot.component;

public class OnlineOrder implements Order{
	
	public OnlineOrder() {
		System.out.println("Online order initialized");
	}

	@Override
	public void createOrder() {
		System.out.println("created online order");
	}

}
