package com.example.springboot.jpahibernateormwithoutspring;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Repository
public class ProductRepository {

	@PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void insertProduct(Product product) {
        entityManager.persist(product);
    }
    
    @Transactional
    public void updateProduct(Product product) {
        entityManager.merge(product);
    }
    
    @Transactional
    public void deleteProduct(Long productId) {

        Product product = entityManager.find(Product.class, productId);

        if (product != null) {
            entityManager.remove(product);
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("Product not found");
        }
    }
    
    @Transactional
    public Product getProduct(Long id) {
        return entityManager.find(Product.class, id);
    }
    
}
