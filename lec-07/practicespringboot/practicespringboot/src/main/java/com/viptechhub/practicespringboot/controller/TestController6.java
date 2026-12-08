package com.viptechhub.practicespringboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot.component.User4;

import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

//@RestController
@Scope(value = "session")
@RequestMapping(value = "/api/")
public class TestController6 {

    @Autowired
    User4 user;

    public TestController6() {
        System.out.println("TestController6 instance initialization");
    }

    @PostConstruct
    public void init() {
        System.out.println(
            "TestController6 object hashCode: " + this.hashCode()
            + " User object hashCode: " + user.hashCode()
        );
    }

    @GetMapping(path = "/fetchUser")
    public ResponseEntity<String> getUserDetails() {
        System.out.println("fetchUser api invoked");
        return ResponseEntity.ok("");
    }
    
    @GetMapping(path = "/logout")
    public ResponseEntity<String> getUserDetails(
            HttpServletRequest request) {

        System.out.println("end the session");

        HttpSession session = request.getSession();
        session.invalidate();

        return ResponseEntity.status(HttpStatus.OK).body("");
    }
}
