package com.viptechhub.practicespringboot_2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot_2.service.UserService3;

@RestController
@RequestMapping("/api")
public class UserController3 {

    private final UserService3 userService;

    public UserController3(UserService3 userService) {
        this.userService = userService;
    }

    @GetMapping("/test")
    public String testAsync() {

        userService.performTaskAsync();

        return "Async task submitted successfully";
    }
}
