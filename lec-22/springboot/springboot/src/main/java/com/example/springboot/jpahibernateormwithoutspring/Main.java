package com.example.springboot.jpahibernateormwithoutspring;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Main {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);
		ProductService service = context.getBean(ProductService.class);
		
		try (Scanner sc = new Scanner(System.in)) {

		    System.out.println("==================================");

		    // Insert Product
		    System.out.println("Enter product name:");
		    String productName = sc.nextLine();

		    System.out.println("Enter product category:");
		    String productCategory = sc.nextLine();

		    service.insertProduct(productName, productCategory);

		    System.out.println("==================================");

		    // Update Product
		    System.out.println("Enter product name for update:");
		    String name = sc.nextLine();

		    System.out.println("Enter product category for update:");
		    String category = sc.nextLine();

		    service.updateProduct(name, category);

		    System.out.println("==================================");

		    // Find Product
		    System.out.println("Enter product id to find:");
		    Long productId = sc.nextLong();
		    sc.nextLine();

		    service.getProduct(productId);

		    System.out.println("==================================");

		    // Delete Product
		    service.deleteProduct(productId);

		    System.out.println("==================================");
		}
		
	}

}
