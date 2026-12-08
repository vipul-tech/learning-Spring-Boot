package com.viptechhub.practicespringboot.component;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

//@Component
@Scope("prototype")
public class User2 {

    public User2() {
        System.out.println("User initialization");
    }

    @PostConstruct
    public void init() {
        System.out.println(
            "User object hashCode: " + this.hashCode()
        );
    }
}
