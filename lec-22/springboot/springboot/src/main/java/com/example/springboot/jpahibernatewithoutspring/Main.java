package com.example.springboot.jpahibernatewithoutspring;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

//For this add persistence.xml file in META-INF folder

public class Main {
	public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("employeePU");

        EntityManager em = emf.createEntityManager();

        EntityTransaction transaction = em.getTransaction();

        try {

            transaction.begin();

            Employee student = new Employee("Vipul", "vipul@gmail.com");

            em.persist(student);

            transaction.commit();

            System.out.println("Employee saved successfully!");

        } catch (Exception e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            em.close();
            emf.close();
        }
    }
}
