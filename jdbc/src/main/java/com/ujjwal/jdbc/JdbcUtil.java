package com.ujjwal.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JdbcUtil {
    static {
        // Load and Register the Driver
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {

        // Establish the connection
        String url = "jdbc:postgresql://localhost:5432/jdbclearning";
        String user = "postgres";
        String password = "@Ujjwal06";

        return DriverManager.getConnection(url, user, password);
    }

    public static void closeConnection(Connection connect, Statement statement) throws SQLException {

        statement.close();
        connect.close();
    }
}
