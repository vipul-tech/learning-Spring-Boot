package com.viptechhub.learningspringboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;

import com.viptechhub.learningspringboot.component.User;

@Configuration
public class AppConfig {
	
	@Bean
	@Primary
	@Lazy
	public User createUserBean() {
		return new User("default123@gmail.com", "default name");
	}
	
	@Bean
	@Lazy
	public User createAnoutherUserBean() {
		return new User("anouther123@gmail.com", "anouther name");
	}

}
