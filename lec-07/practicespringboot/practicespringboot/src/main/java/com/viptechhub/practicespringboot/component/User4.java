package com.viptechhub.practicespringboot.component;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

//@Component
public class User4 {

    public User4() {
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
