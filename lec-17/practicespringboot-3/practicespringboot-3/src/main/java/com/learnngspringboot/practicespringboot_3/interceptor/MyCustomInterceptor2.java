package com.learnngspringboot.practicespringboot_3.interceptor;

import java.lang.reflect.Method;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import com.learnngspringboot.practicespringboot_3.annotation.MyCustomAnnotation;

@Component
@Aspect
public class MyCustomInterceptor2 {
	
	@Around("@annotation(com.learnngspringboot.practicespringboot_3.annotation.MyCustomAnnotation)")
	public void invoke(ProceedingJoinPoint joinPoint) throws Throwable {
		System.out.println("do something before actual method");
		
		Method method = ((MethodSignature)joinPoint.getSignature()).getMethod();
		if(method.isAnnotationPresent(MyCustomAnnotation.class)) {
			MyCustomAnnotation annotation = method.getAnnotation(MyCustomAnnotation.class);
			System.out.println("name from annotation : " + annotation.name());
		}
		
		joinPoint.proceed();
		System.out.println("do something after actual method");
	}
	
}
