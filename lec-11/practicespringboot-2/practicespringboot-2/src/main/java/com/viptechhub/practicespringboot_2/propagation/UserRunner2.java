package com.viptechhub.practicespringboot_2.propagation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//@Component
public class UserRunner2 implements CommandLineRunner{
	
	private final UserServicePropagation userServicePropagation;

    public UserRunner2(UserServicePropagation userServicePropagation) {
        this.userServicePropagation = userServicePropagation;
    }

    @Override
    public void run(String... args) {
    	System.out.println("Running UserRunner2...");
    	System.out.println("Transactional method...");
    	userServicePropagation.updateUser();
    	System.out.println("Non-Transactional method...");
    	userServicePropagation.updateUserFromNonTransactionalMethod();
    	System.out.println("===========================Isolation Level Testing=============================");
    	userServicePropagation.updateUserIsolation();
    }
    
}
