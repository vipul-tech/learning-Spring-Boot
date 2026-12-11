package com.learnngspringboot.practicespringboot_3.service;

import org.springframework.stereotype.Service;

import com.learnngspringboot.practicespringboot_3.annotation.MyCustomAnnotation;

@Service
public class UserService {
	
	public void getUser() {
		System.out.println("hitting db to get user data");
	}
	
	@MyCustomAnnotation(name="updateUser")
	public void updateUser() {
		System.out.println("hitting db to update user data");
	}

}
