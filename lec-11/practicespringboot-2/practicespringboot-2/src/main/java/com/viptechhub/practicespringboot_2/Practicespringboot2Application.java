package com.viptechhub.practicespringboot_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
//@EnableTransactionManagement is optional, @SpringBootApplication already include @EnableTransactionManagement
@EnableAsync
public class Practicespringboot2Application {

	public static void main(String[] args) {
		SpringApplication.run(Practicespringboot2Application.class, args);
	}

}
