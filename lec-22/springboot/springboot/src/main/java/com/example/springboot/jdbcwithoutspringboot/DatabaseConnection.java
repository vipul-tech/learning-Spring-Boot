package com.example.springboot.jdbcwithoutspringboot;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public Connection getConnection() {
        try {

            // MySQL Driver class loading
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection with DB
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/learnspringboot", "root", "root");

        } catch (ClassNotFoundException | SQLException e) {
            //handle exception
        }

        return null;
    }
}
