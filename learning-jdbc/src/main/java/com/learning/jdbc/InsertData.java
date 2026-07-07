package com.learning.jdbc;

import java.sql.*;

public class InsertData {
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
//            String sql = "Insert into student values(1, 'James Camaroon', 'james123@gmail.com', 'Male')";
//            // java -> sql is done using Statement interface
//            // Step 3 : Create Statement
//            Statement stmt = connect.createStatement();
//
//            // Step 4 : Execute the query
//            stmt.execute(sql);
//
//            //  Step 5 : Close the conection
//            connect.close();
//            System.out.println("Data Inserted");

//            String insert = "Insert into student values(2, 'Amitha', 'amitha123@gmail.com', 'Female')";
//            Statement stmt1 = connect.createStatement();
//            stmt1.execute(insert);
//            connect.close();

//              String insert = "Insert into student values(1, 'Arjun', 'arjub123@gmail.com', 'Male')";
//              Statement stmt1 = connect.createStatement();
//              stmt1.execute(insert);
//              connect.close();

                String insert = "Insert into student values(3, 'Shesh', 'shesh123@gmail.com', 'Male')";
                Statement stmt1 = connect.createStatement();
                stmt1.execute(insert);
                connect.close();


//              String select = "Select * from student";
//              Statement stmt2 = connect.createStatement();
//              stmt2.executeQuery(select);
//              connect.close();

        } catch(ClassNotFoundException e){
            System.out.println("Driver not found");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
