package com.cms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {

    // Change the database name in this line
    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdb";
    
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "rAfi@415139"; // <-- Make sure this is correct

    public static Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
//        if(connection!=null) {
//        	System.out.println("Here is the connection");
//        }
        return connection;
    }
}