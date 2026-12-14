package com.example.springboot.jdbcwithspringboot;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService {
	
	@Autowired
	UserRepository repository;
	
	public void createTable() {
		repository.createTable();
	}
	
	public void insertUser(String name, int age) {
		repository.insertUser(name, age);
	}
	
	public List<User> getUsers(){
		return repository.getUsers();
	}
}
