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

	public UserDetails saveUser2(UserDetails user) {
		return repository.save(user);
	}

	public UserDetails updateUser(Long id, UserDetails user) {
		UserDetails existingUser = repository.findById(id).get();
		existingUser.setName(user.getName());
		existingUser.setEmail(user.getEmail());
		return repository.save(existingUser);
	}
}
