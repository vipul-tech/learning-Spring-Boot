package com.example.springboot.jdbcwithspringboot;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);
		UserService service = context.getBean(UserService.class);
		
		try {

            // Step 1: Create table
			service.createTable();

            // Step 2: Insert users
			service.insertUser("Vipul Kumar", 25);
			service.insertUser("Pratibha Mishra", 28);
			service.insertUser("Sunil Rao", 24);

            // Step 3: Read users
			List<User> userList = service.getUsers();
			for(User user : userList) {
				System.out.println(user.userId + " " + user.userName + " " + user.age);
			}

        } catch (RuntimeException e) {
            System.out.println("Application Error: " + e.getMessage());
            e.printStackTrace();
        }
	}

}
