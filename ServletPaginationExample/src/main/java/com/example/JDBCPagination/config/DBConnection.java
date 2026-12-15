package com.example.JDBCPagination.config;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	// Database connection details
	private static final String URL = "jdbc:mysql://localhost:3306/companydb";

	private static final String USERNAME = "root";

	private static final String PASSWORD = "Root.";

	// Establish database connection
	public static Connection getConnection() throws SQLException {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("MySQL JDBC Driver Loaded Successfully!");

		} catch (ClassNotFoundException e) {
			throw new SQLException("JDBC Driver not found", e);
		}

		Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		System.out.println("Database Connected Successfully!");
		return connection;

	}
}
