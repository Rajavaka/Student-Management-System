package com.student.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Raja@6878";  // change if your MySQL password is different
    
    

    public static Connection getConnection() {
        Connection con = null;
        try {
            System.out.println("Trying to connect to database...");
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "Raja@6878"
            );

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {
            System.out.println("DATABASE CONNECTION FAILED!");
            e.printStackTrace();
        }
        return con;
    }
    public static void main(String[] args) {
        Connection con = getConnection();
        if (con != null) {
            System.out.println("Connection TEST SUCCESS");
        } else {
            System.out.println("Connection TEST FAILED");
        }
    }
}