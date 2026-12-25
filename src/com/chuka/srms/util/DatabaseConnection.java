package com.chuka.srms.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            LoggingUtil.severe("MySQL JDBC Driver not found", e);
            throw new SQLException("MySQL JDBC Driver not found. Check lib folder.", e);
        }
        try {
            return DriverManager.getConnection(
                    Config.getDbUrl(),
                    Config.getDbUser(),
                    Config.getDbPassword()
            );
        } catch (SQLException e) {
            LoggingUtil.severe("Database connection failed: " + e.getMessage(), e);
            throw e;
        }
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                LoggingUtil.severe("Error closing DB connection: " + e.getMessage(), e);
            }
        }
    }
}