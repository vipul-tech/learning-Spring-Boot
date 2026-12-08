package com.viptechhub.practicespringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot.component.Student2;
import com.viptechhub.practicespringboot.component.User3;

import jakarta.annotation.PostConstruct;

//@RestController
@Scope("request")
@RequestMapping("/api/")
public class TestController4 {

    @Autowired
    User3 user;

    @Autowired
    Student2 student;

    public TestController4() {
        System.out.println("TestController1 instance initialization");
    }

    @PostConstruct
    public void init() {
        System.out.println(
            "TestController4 object hashCode: " + this.hashCode()
            + " User object hashCode: " + user.hashCode()
            + " Student object hashCode: " + student.hashCode()
        );
    }

    @GetMapping("/fetchUser")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("fetchUser api invoked");
        return ResponseEntity.ok("");
    }
}
