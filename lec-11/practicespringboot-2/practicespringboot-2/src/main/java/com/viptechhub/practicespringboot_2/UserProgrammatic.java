package com.viptechhub.practicespringboot_2;

import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;

@Component
public class UserProgrammatic {
	
	PlatformTransactionManager userTransactionManager;
	
	public UserProgrammatic(PlatformTransactionManager userTransactionManager) {
		this.userTransactionManager = userTransactionManager;
	}

	public void updateUserProgrammaticApproach1() {
		TransactionStatus status = userTransactionManager.getTransaction(null);
		
		try {
			//some initial set of DB operations
			System.out.println("insert query run1");
			System.out.println("update query run1");
			userTransactionManager.commit(status);
		}
		catch(Exception e) {
			userTransactionManager.rollback(status);
		}
	}
	
}
