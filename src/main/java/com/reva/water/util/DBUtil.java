package com.reva.water.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    
    private static final String URL = "jdbc:mysql://localhost:3306/javaproject";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "0315";
    
    static {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } 
        catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    public static Connection getDBConnection() {
        try {
            Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            return conn;
        } 
        catch (SQLException e) 
        {
            e.printStackTrace();
            return null;
        }
    }
}