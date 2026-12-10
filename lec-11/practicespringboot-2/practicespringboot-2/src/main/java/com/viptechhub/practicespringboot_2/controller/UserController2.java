package com.viptechhub.practicespringboot_2.controller;

import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.viptechhub.practicespringboot_2.service.UserService2;

//@RestController
@RequestMapping("/api")
public class UserController2 {

    @Autowired
    UserService2 userService;

    @GetMapping("/getUser")
    public String getUserMethod() {

        CompletableFuture<String> result =
                userService.performTaskAsync();

        String output = null;

        try {
            output = result.get();

            System.out.println(output);

        } catch (Exception e) {
            System.out.println("Some exception");
        }

        return output;
    }
}
