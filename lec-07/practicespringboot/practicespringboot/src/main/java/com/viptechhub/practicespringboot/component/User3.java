package com.viptechhub.practicespringboot.component;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

//@Component
//@Scope("request")
@Scope(value = "request", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class User3 {

    public User3() {
        System.out.println("User initialization");
    }

    @PostConstruct
    public void init() {
        System.out.println(
            "User object hashCode: " + this.hashCode()
        );
    }
    
    public void dummyMethod() {
    	
    }
}
