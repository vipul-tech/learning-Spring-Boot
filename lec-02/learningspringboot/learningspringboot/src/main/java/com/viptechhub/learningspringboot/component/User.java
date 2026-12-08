package com.viptechhub.learningspringboot.component;

//@Component
public class User {
	
	String username;
	String email;
	
//	If below parameterised constructor is un-commented, then application will fail to start
//	Because Spring dæs not know what to pass in these Constructor parameters.
	
//	So, What to do?
//			@8ean comes into the picture, where we provide the configuration details and tells
//			Spring boot to use it while creating a Bean.
			
	public User(String username, String email) {
		super();
		this.username = username;
		this.email = email;
		System.out.println("User bean");
	}
	
//	So when we don't provide any constructor, then Spring boot will internally call new User() 
//	to create an instance of this class.
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
