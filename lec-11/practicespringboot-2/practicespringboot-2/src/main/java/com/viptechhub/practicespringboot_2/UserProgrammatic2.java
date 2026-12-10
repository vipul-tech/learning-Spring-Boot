package com.viptechhub.practicespringboot_2;

import org.springframework.stereotype.Component;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

@Component
public class UserProgrammatic2 {
	
	TransactionTemplate transactionTemplate;

	public UserProgrammatic2(TransactionTemplate transactionTemplate) {
		this.transactionTemplate = transactionTemplate;
	}
	
	public void updateUserProgrammaticApproach2() {
		TransactionCallback<TransactionStatus> dbOperationsTask = (TransactionStatus status) -> {
			System.out.println("insert query run2");
			System.out.println("update query run2");
			return status;
		};
		transactionTemplate.execute(dbOperationsTask);
	}


}
