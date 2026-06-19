package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/cricket_tournament_db";

    private static final String USER = "root";

    private static final String PASSWORD = "Jyoti@88";

    public static Connection getConnection() {

        try {

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD);

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Database Connection Failed",
                    e);
        }
    }
}
