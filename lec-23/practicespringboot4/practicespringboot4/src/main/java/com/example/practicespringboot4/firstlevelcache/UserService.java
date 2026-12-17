package com.example.practicespringboot4.firstlevelcache;

import org.springframework.stereotype.Service;

@Service
public class UserService {
	
	UserRepository repository;

	public UserService(UserRepository repository) {
		this.repository = repository;
	}
	
	public void saveUser(UserDetails user) {
		repository.save(user);
	}
	
	public UserDetails getUser(Long id) {
		return repository.findById(id).get();
	}
}
