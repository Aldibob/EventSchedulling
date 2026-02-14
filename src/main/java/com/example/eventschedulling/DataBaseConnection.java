package com.example.eventschedulling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

class DatabaseConnection {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/eventdb";
    private static final String USER = "postgres";
    private static final String PASSWORD = "1488";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
