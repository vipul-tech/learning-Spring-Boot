package com.viptechhub.practicespringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot.component.Student;
import com.viptechhub.practicespringboot.component.User2;

import jakarta.annotation.PostConstruct;

//@RestController
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@RequestMapping("/api/")
public class TestController3 {

    @Autowired
    User2 user;

    @Autowired
    Student student;

    public TestController3() {
        System.out.println("TestController3 instance initialization");
    }

    @PostConstruct
    public void init() {
        System.out.println(
            "TestController3 object hashCode: " + this.hashCode() +
            " User object hashCode: " + user.hashCode() +
            " Student object hashCode: " + student.hashCode()
        );
    }

    @GetMapping("/fetchUser3")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("fetchUser api invoked");
        return ResponseEntity.ok("");
    }
}
