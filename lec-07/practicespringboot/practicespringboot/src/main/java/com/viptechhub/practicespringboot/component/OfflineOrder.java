package com.viptechhub.practicespringboot.component;

public class OfflineOrder implements Order{
	
	public OfflineOrder() {
		System.out.println("Offline order initialized");
	}

	@Override
	public void createOrder() {
		System.out.println("created offline order");
	}

}
