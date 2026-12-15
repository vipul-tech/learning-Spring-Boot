package com.example.springboot.jpawithspring;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
@Transactional
public class UserRepository {
	
//	This annotation is used in place of @Autowired 
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public void insert(UserDetails user) {
		entityManager.persist(user);
	}
	
	public void update(UserDetails user, int id) {
		UserDetails user1 = entityManager.find(UserDetails.class, id);
		if(user1!=null)
			entityManager.merge(user);
	}
	
	public void deleteById(int id) {
		UserDetails user = entityManager.find(UserDetails.class, id);
		entityManager.remove(user);
	}
	
	public UserDetails findById(int id) {
		return entityManager.find(UserDetails.class, id);
	}	
}
