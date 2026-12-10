package com.viptechhub.practicespringboot_2.service;

import java.util.concurrent.CompletableFuture;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

//@Component
public class UserService2 {

    @Async
    public CompletableFuture<String> performTaskAsync() {
    	try {
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        return CompletableFuture.completedFuture(
            "async task result"
        );
    }
}
