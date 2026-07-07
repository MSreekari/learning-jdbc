package com.learning.jdbc;

import java.sql.*;

public class FetchData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbcpractice";
        String username = "root";
        String password = "root";
        try{
            // java.lang
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Class loaded successfully");

            // Step 2 : create connection
            Connection connect = DriverManager.getConnection(url, username, password);
            System.out.println("Connection Created");

            // Write a query
            // Fetch data query
            String select = "Select * from student";
            Statement stmt2 = connect.createStatement();
            ResultSet set = stmt2.executeQuery(select);
            while(set.next()){
                System.out.println(set.getInt(1) + " " + set.getString(2) + " " + set.getString(3) + " " + set.getString(4));
            }
            connect.close();

        } catch(ClassNotFoundException e){
            System.out.println("Driver not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
