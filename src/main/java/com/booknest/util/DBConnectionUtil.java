package com.booknest.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnectionUtil {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/booknest";
        String username = "root";
        String password = "root123";

        return DriverManager.getConnection(url, username, password);
    }
}
