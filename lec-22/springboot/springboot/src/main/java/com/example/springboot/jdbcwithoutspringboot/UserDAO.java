package com.example.springboot.jdbcwithoutspringboot;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDAO {

    public void createUserTable() {
    	Connection connection = null;
        try {
//        	get connection object
            connection = new DatabaseConnection().getConnection();

            Statement statementQuery = connection.createStatement();

            String sql = "CREATE TABLE users(user_id INT AUTO_INCREMENT PRIMARY KEY, user_name VARCHAR(100), age INT)";

            statementQuery.executeUpdate(sql);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
        	try {
				connection.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
        }
    }

    public void createUser(String userName, int userAge) {
        try {
            Connection connection = new DatabaseConnection().getConnection();

            String sqlQuery = "INSERT INTO users(user_name, age) VALUES (?, ?)";

            PreparedStatement preparedQuery = connection.prepareStatement(sqlQuery);

            preparedQuery.setString(1, userName);
            preparedQuery.setInt(2, userAge);

            preparedQuery.executeUpdate();

        } catch (SQLException e) {
            // handle exception
        } finally {
            // close preparedQuery and db connection
        }
    }

    public void readUsers() {
        try {
            Connection connection = new DatabaseConnection().getConnection();

            String sqlQuery = "SELECT * FROM users";

            PreparedStatement preparedQuery = connection.prepareStatement(sqlQuery);

            ResultSet output = preparedQuery.executeQuery();

            while (output.next()) {

                String userDetails =
                		  output.getInt("user_id") +
                    ":" + output.getString("user_name") +
                    ":" + output.getInt("age");

                System.out.println(userDetails);
            }

        } catch (SQLException e) {
            // handle exception
        } finally {
            // close preparedQuery and db connection
        }
    }
}
