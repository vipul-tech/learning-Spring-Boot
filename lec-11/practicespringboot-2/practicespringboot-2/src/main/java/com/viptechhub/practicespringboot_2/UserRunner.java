package com.viptechhub.practicespringboot_2;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class UserRunner implements CommandLineRunner {
	
	private final UserDeclarative userDeclarative;
	private final UserProgrammatic userProgrammatic;
	private final UserProgrammatic2 userProgrammatic2;
	
	public UserRunner(UserDeclarative userDeclarative, UserProgrammatic userProgrammatic, UserProgrammatic2 userProgrammatic2) {
		this.userDeclarative = userDeclarative;
		this.userProgrammatic = userProgrammatic;
		this.userProgrammatic2 = userProgrammatic2;
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("UserRunner is executing...");
		System.out.println("Declarative...");
		userDeclarative.updateUserDeclarative();
		System.out.println("Programmatic Approach 1...");
		userProgrammatic.updateUserProgrammaticApproach1();
		System.out.println("Programmatic Approach 2...");
		userProgrammatic2.updateUserProgrammaticApproach2();
	}

}
