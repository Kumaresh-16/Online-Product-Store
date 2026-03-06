package com.onlineproductstore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/online_store_db";
    private static final String USER = "root";           // your MySQL username
    private static final String PASSWORD = "Hari@12316";  // your MySQL password

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            // System.out.println("✅ Connected to database");
        } catch (SQLException e) {
            System.out.println("❌ Connection error: " + e.getMessage());
        }
        return conn;
    }
}