package com.viptechhub.practicespringboot_2.propagation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.DefaultTransactionDefinition;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.transaction.support.TransactionTemplate;

@Component
public class UserDAO {
	
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
//    if(parent txn present)
//    	Suspend the parent txn;
//    	Create a new Txn and once finished;
//    	Resume the parent txn;
//    else
//    	Create new transaction and execute the method;
	
//	@Transactional(propagation = Propagation.SUPPORTS)
//	if(parent txn present)
//		use it;
//	else
//		Execute the method without any transaction;
	
//	@Transactional(propagation = Propagation.NOT_SUPPORTED)
//	if(parent txn present)
//		Suspend the parent txn;
//		Execute the method without any transaction;
//		Resume the parent txn;
//	else
//		Execute the method without any transaction;
		
//	@Transactional(propagation = Propagation.MANDATORY)
//	if(parent txn present)
//		Use it;
//	else
//		Throw exception;
	
//	@Transactional(propagation = Propagation.NEVER)
//	if(parent txn present)
//		Throw exception;
//	Else
//		Execute the method without any transaction;
	
//	@Transactional(propagation = Propagation.NESTED)
//	1. NESTED generally requires an existing transaction to create a savepoint.
//	2. It is commonly supported by JDBC transaction managers when the underlying database supports savepoints.
//	3. JpaTransactionManager does not provide nested transaction support by default.
//	4. If the nested operation rolls back to its savepoint, the outer transaction can continue.
//	5. If the outer transaction rolls back, all its nested changes are rolled back too.
	
	@Transactional(propagation = Propagation.REQUIRED)
//	if(parent txn present)
//		use it;
//	else
//		Create new transaction;
	
    public void dbOperationWithRequiredPropagation() {

        boolean isTransactionActive =
                TransactionSynchronizationManager.isActualTransactionActive();

        String currentTransactionName =
                TransactionSynchronizationManager.getCurrentTransactionName();

        System.out.println("**************************");

        System.out.println("Transaction active: " + isTransactionActive);

        System.out.println("Current transaction name: " + currentTransactionName);
        
        System.out.println("**************************");
    }
	
	@Autowired
	private PlatformTransactionManager userTransactionManagerProgrammatic;

    public void dbOperationWithRequiredPropagationUsingProgrammaticApproach() {

        DefaultTransactionDefinition transactionDefinition =
                new DefaultTransactionDefinition();

        transactionDefinition.setName("Testing REQUIRED propagation Programmatic");

        transactionDefinition.setPropagationBehavior(
                TransactionDefinition.PROPAGATION_REQUIRED);

        TransactionStatus status =
        		userTransactionManagerProgrammatic.getTransaction(transactionDefinition);

        try {
            // Execute database operation

            System.out.println("****************************");

            System.out.println("Propagation.REQUIRED Programmatic: Is transaction active: "
                    + TransactionSynchronizationManager.isActualTransactionActive());

            System.out.println("Propagation.REQUIRED Programmatic: Current transaction name: "
                    + TransactionSynchronizationManager.getCurrentTransactionName());

            System.out.println("****************************");

            userTransactionManagerProgrammatic.commit(status);

        } catch (Exception e) {

        	userTransactionManagerProgrammatic.rollback(status);
            e.printStackTrace();
        }
    }
    
    @Autowired
    private TransactionTemplate transactionTemplate;

    public UserDAO(TransactionTemplate transactionTemplate) {
        this.transactionTemplate = transactionTemplate;
    }

    public void dbOperationWithRequiredPropagationUsingProgrammaticApproach2() {

        TransactionCallback<TransactionStatus> operations =
                (TransactionStatus status) -> {

            // Execute database operation

            System.out.println("****************************");

            System.out.println("Propagation.REQUIRED Programmatic Approach 2: Is transaction active: "
                    + TransactionSynchronizationManager
                    .isActualTransactionActive());

            System.out.println("Propagation.REQUIRED Programmatic Approach 2: Current transaction name: "
                    + TransactionSynchronizationManager
                    .getCurrentTransactionName());

            System.out.println("****************************");

            return status;
        };

        transactionTemplate.execute(operations);
    }
    
}
