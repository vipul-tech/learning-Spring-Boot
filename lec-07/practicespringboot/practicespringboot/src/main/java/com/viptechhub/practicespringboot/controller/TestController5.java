package com.viptechhub.practicespringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot.component.User3;

import jakarta.annotation.PostConstruct;

//@RestController
@Scope("singleton")
@RequestMapping("/api/")
public class TestController5 {

    @Autowired
    User3 user;

    public TestController5() {
        System.out.println("TestController5 instance initialization");
    }

    @PostConstruct
    public void init() {
        System.out.println(
            "TestController1 object hashCode: " + this.hashCode()
            + " User object hashCode: " + user.hashCode()
        );
    }

    @GetMapping("/fetchUser")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("fetchUser api invoked");
        user.dummyMethod();
        return ResponseEntity.ok("");
    }
}

