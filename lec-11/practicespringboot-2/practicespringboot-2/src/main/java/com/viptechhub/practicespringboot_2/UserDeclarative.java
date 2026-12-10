package com.viptechhub.practicespringboot_2;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class UserDeclarative {

	@Transactional(transactionManager = "userTransactionManager")
	public void updateUserDeclarative() {
		//SOME DB OPERATIONS

		System.out.println("Transaction started");
		System.out.println("UPDATE QUERY TO update the user db values");
		System.out.println("Transaction completed");
	}
	
	
	
	@Transactional(transactionManager = "userTransactionManager")
	public void updateUserProgrammaticApproach2() {
		//SOME DB OPERATIONS

		System.out.println("Transaction started");
		System.out.println("UPDATE QUERY TO update the user db values");
		System.out.println("Transaction completed");
	}

}
