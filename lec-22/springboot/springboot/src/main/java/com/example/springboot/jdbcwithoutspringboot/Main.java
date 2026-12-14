package com.example.springboot.jdbcwithoutspringboot;

public class Main {

    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();

        try {

            // Step 1: Create table
            userDAO.createUserTable();

            // Step 2: Insert users
            userDAO.createUser("Vipul", 25);
            userDAO.createUser("Rahul", 28);
            userDAO.createUser("Amit", 24);

            // Step 3: Read users
            userDAO.readUsers();

        } catch (RuntimeException e) {

            System.out.println(
                "Application Error: " + e.getMessage()
            );

            e.printStackTrace();
        }
    }
}

