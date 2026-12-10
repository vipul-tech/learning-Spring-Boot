package com.viptechhub.practicespringboot_2.config;

import java.lang.reflect.Method;

import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.stereotype.Component;

@Configuration
public class AppConfig5 implements AsyncConfigurer {

    @Autowired
    private DefaultAsyncUncaughtExceptionHandler
            asyncUncaughtExceptionHandler;

    @Override
    public AsyncUncaughtExceptionHandler
            getAsyncUncaughtExceptionHandler() {

        return asyncUncaughtExceptionHandler;
    }
}

@Component
class DefaultAsyncUncaughtExceptionHandler
        implements AsyncUncaughtExceptionHandler {

    @Override
    public void handleUncaughtException(
            Throwable ex,
            Method method,
            Object... params) {

        System.out.println(
            "Inside custom Async Exception Handler"
        );

        System.out.println("Exception: " + ex);
        System.out.println("Method: " + method.getName());

        // Logging can be done here
    }
}
