package com.example.springboot.jpawithspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
    	ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);
    	UserRepository repository = context.getBean(UserRepository.class);
    	
    	try {
    		UserDetails user = new UserDetails("Vipul Kumar", "kumarvipul1513@gmail.com");
//    		repository.update(user, 1);
//    		repository.insert(user);
//    		repository.deleteById(1);
    		UserDetails user1 = repository.findById(2);
    		System.out.println(user1.getUserId() + " " + user1.getUserName() + " " + user1.getEmail());
    	} catch(RuntimeException e) {
    		System.out.println("Application error : " + e.getMessage());
    		e.printStackTrace();
    	} finally {
    		context.close();
    	}
    }
}
