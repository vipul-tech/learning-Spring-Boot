package com.viptechhub.practicespringboot.component;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
@Profile("qa")
public class NoSQLConnection2 {

	@Value("${name}")
	String name;
	
	@Value("${password}")
	String password;
	
	@PostConstruct
	public void init() {
		System.out.println("NoSQL => name : " + name + " password : " + password);
	}

}
