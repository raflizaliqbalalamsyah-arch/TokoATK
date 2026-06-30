package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Sesuaikan dengan settingan MySQL kamu
    private static final String URL      = "jdbc:mysql://localhost:3306/db_atk";
    private static final String USER     = "root";
    private static final String PASSWORD = ""; // kosong jika XAMPP default

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver tidak ditemukan: " + e.getMessage());
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}