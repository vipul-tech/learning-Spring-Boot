package com.viptechhub.practicespringboot.component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

//@Component
@Scope("prototype")
public class Student2 {

    @Autowired
    User3 user;

    public Student2() {
        System.out.println("Student instance initialization");
    }

    @PostConstruct
    public void init() {
        System.out.println(
            "Student object hashCode: " + this.hashCode()
            + " User object hashCode: " + user.hashCode()
        );
    }
}
