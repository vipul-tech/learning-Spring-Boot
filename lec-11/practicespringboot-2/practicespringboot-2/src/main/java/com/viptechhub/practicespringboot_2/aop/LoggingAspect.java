package com.viptechhub.practicespringboot_2.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Component 
@Aspect
public class LoggingAspect {

//	matches a particular method in a particular class
	@Before("execution(public String com.viptechhub.practicespringboot_2.controller.EmployeeController.fetchEmployee())")
	public void beforeMethod() {
		System.out.println("inside before method Aspect");
	}
	
//	matches any method in EmployeeController with any return type & no parameter
	@After("execution(* com.viptechhub.practicespringboot_2.controller.EmployeeController.*())")
	public void afterMethod() {
		System.out.println("inside after method Aspect");
	}
	
//	matches fetchEmployee method in "com.viptechhub.practicespringboot_2.controller" package & sub-package classes
	@After("execution(String com.viptechhub.practicespringboot_2.controller..fetchEmployee())")
	public void afterMethod2() {
		System.out.println("inside after method2 Aspect");
	}
	
//	within :- matches all methods within any class or package
	@Before("within(com.viptechhub.practicespringboot_2.controller.EmployeeController)")
	public void beforeMethod2() {
		System.out.println("inside before method2 Aspect");
	}
	
//	@within :- matches any method in a class which has this annotation
	@After("@within(org.springframework.stereotype.Service)")
	public void afterMethod3() {
		System.out.println("inside after method3 @within Aspect");
	}
	
//	matches any method that is annotated with given annotation
	@Before("@annotation(org.springframework.web.bind.annotation.DeleteMapping)")
	public void beforeMethod3() {
		System.out.println("inside before method3 @annotation Aspect");
	}
	
//	matches any method with particular arguments or parameters
	@Before("args(int, String)")
	public void beforeMethod4() {
		System.out.println("inside before method4 args Aspect");
	}
	
//	matches any method with particular parameters and that parameter class is annotated with particular annotation
	@After("execution(* com.viptechhub.practicespringboot_2.controller..*(..)) "
			+ "&& @args(org.springframework.stereotype.Service)")
	public void afterMethod4() {
		System.out.println("inside after method4 @args Aspect");
	}
	
//	matches any method on a particular instance of a class
//	Run /fetchEmployee3 api for this
	@Before("target(com.viptechhub.practicespringboot_2.utility.EmployeeUtil)")
	public void beforeMethod5() {
		System.out.println("inside before method5 target Aspect");
	}

//	custom pointcut, for this call any method
	@Pointcut("execution(* com.viptechhub.practicespringboot_2.controller.EmployeeController.*())")
	public void customPointcutName() {
		
	}
	
	@After("customPointcutName()")
	public void afterMethod5() {
		System.out.println("inside after method5 customPointcut Aspect");
	}
	
//	around type advice
	@Around("@annotation(org.springframework.web.bind.annotation.DeleteMapping)")
	public void aroundMethod(ProceedingJoinPoint joinPoint) throws Throwable{
		System.out.println("inside around type before method Aspect");
		joinPoint.proceed();
		System.out.println("inside around type after method Aspect");
	}

}
