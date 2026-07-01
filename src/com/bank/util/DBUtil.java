package com.bank.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBUtil {
	private static final String URL="jdbc:mysql://localhost:3306/bankdb";
	private static final String USER="YOUR_USERNAME";
	private static final String PASSWORD="YOUR_PASSWORD";
	private DBUtil() {
		
	}
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL,USER,PASSWORD);
	}
}
