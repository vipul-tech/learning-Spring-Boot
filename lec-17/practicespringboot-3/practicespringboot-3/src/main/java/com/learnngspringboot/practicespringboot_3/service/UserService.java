package com.learnngspringboot.practicespringboot_3.service;

import org.springframework.stereotype.Service;

import com.learnngspringboot.practicespringboot_3.annotation.MyCustomAnnotation;
import com.learnngspringboot.practicespringboot_3.hateoas.UserResponse;

@Service
public class UserService {
	
	public void getUser() {
		System.out.println("hitting db to get user data");
	}
	
	@MyCustomAnnotation(name="updateUser")
	public void updateUser() {
		System.out.println("hitting db to update user data");
	}

//	HATEOAS
	public UserResponse getUserHATEOAS() {
		UserResponse response = new UserResponse();
		response.setUserID("101");
		response.setName("Vipul");
		response.setVerifyStatus("NOT_YET_VERIFIED");
		return response;
	}

}
