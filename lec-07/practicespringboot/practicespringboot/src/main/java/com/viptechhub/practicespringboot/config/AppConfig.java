package com.viptechhub.practicespringboot.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.viptechhub.practicespringboot.component.OfflineOrder;
import com.viptechhub.practicespringboot.component.OnlineOrder;
import com.viptechhub.practicespringboot.component.Order;

//@Configuration
public class AppConfig {
	
	@Bean
	public Order createOrderBean(@Value("${isOnlineOrder}") boolean isOnlineOrder) {
		if(isOnlineOrder)
			return new OnlineOrder();
		else
			return new OfflineOrder();
	}

}
