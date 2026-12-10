package com.viptechhub.practicespringboot_2.propagation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

@Component
public class UserServicePropagation {

	@Autowired
    UserDAO userDAO;

    // First method: Transactional
	@Transactional
    public void updateUser() {

        System.out.println("Is transaction active: "
                + TransactionSynchronizationManager.isActualTransactionActive());

        System.out.println("Current transaction name: "
                + TransactionSynchronizationManager.getCurrentTransactionName());

        System.out.println("Some initial DB operation");

        userDAO.dbOperationWithRequiredPropagation();
        
//        userDAO.dbOperationWithRequiredPropagationUsingProgrammaticApproach();
        
//        userDAO.dbOperationWithRequiredPropagationUsingProgrammaticApproach2();

        System.out.println("Some final DB operation");
    }

    // Second method: Non-transactional
    public void updateUserFromNonTransactionalMethod() {

        System.out.println("Is transaction active: "
                + TransactionSynchronizationManager.isActualTransactionActive());

        System.out.println("Current transaction name: "
                + TransactionSynchronizationManager.getCurrentTransactionName());

        System.out.println("Some initial DB operation");

        userDAO.dbOperationWithRequiredPropagation();
        
//        userDAO.dbOperationWithRequiredPropagationUsingProgrammaticApproach();
        
//        userDAO.dbOperationWithRequiredPropagationUsingProgrammaticApproach2();

        System.out.println("Some final DB operation");
    }
    
//    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT)
//    NULL
//    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_UNCOMMITTED)
//    1
//    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.READ_COMMITTED)
//    2
//    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.REPEATABLE_READ)
//    4
    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.SERIALIZABLE)
//    8
    public void updateUserIsolation() {
    	
    	System.out.println("=====" + TransactionSynchronizationManager.getCurrentTransactionIsolationLevel() + 
				"=====");

        System.out.println("Transaction started");

        // Execute database update queries

        System.out.println("Transaction completed");
    }
    
}
