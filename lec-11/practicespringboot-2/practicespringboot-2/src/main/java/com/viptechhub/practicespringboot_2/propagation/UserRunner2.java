package com.viptechhub.practicespringboot_2.propagation;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class UserRunner2 implements CommandLineRunner{
	
	private final UserServicePropagation userDeclarativePropagation;

    public UserRunner2(UserServicePropagation userDeclarativePropagation) {
        this.userDeclarativePropagation = userDeclarativePropagation;
    }

    @Override
    public void run(String... args) {
    	System.out.println("Running UserRunner2...");
    	System.out.println("Transactional method...");
    	userDeclarativePropagation.updateUser();
    	System.out.println("Non-Transactional method...");
    	userDeclarativePropagation.updateUserFromNonTransactionalMethod();
    }
    
}
