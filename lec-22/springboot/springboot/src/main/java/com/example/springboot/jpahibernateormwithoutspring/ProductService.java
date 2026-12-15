package com.example.springboot.jpahibernateormwithoutspring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository repository;
	
    public void insertProduct(String productName, String category) {
    	Product product = new Product(productName, category);
    	try {
    		repository.insertProduct(product);
    		System.out.println("Inserted product sucessfully!");
    	} catch(Exception e) {
    		System.out.println("Some error " + e.getMessage());
    		e.printStackTrace();
    	}
    }
    
    public void updateProduct(String productName, String category) {
    	Product product = new Product(productName, category);
    	try {
    		repository.updateProduct(product);
    		System.out.println("Updated product sucessfully!");
    	} catch(Exception e) {
    		System.out.println("Some error " + e.getMessage());
    		e.printStackTrace();
    	}
    }
    
    public void deleteProduct(Long id) {
    	try {
    		repository.deleteProduct(id);
    		System.out.println("Deleted product with " + id + " successfully!");
    	} catch(Exception e) {
    		System.out.println("Some error " + e.getMessage());
    		e.printStackTrace();
    	}
    }
    
    public void getProduct(Long id) {
    	try {
    		Product product = repository.getProduct(id);
        	System.out.println("=======Product Details=======");
        	System.out.println(product.getProductId() + " " + product.getName() + " " + product.getCategory());
    	} catch(Exception e) {
    		System.out.println("Some error " + e.getMessage());
    		e.printStackTrace();
    	}
    }
    
}
