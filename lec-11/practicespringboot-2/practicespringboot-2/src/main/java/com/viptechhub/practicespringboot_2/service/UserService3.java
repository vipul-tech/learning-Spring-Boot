package com.viptechhub.practicespringboot_2.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component
public class UserService3 {

    @Async
    public void performTaskAsync() {

        int i = 0;

        System.out.println(5 / i);
    }
}
