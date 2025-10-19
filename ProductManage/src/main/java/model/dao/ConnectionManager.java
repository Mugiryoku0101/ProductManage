package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManager {
	private static final String URL = "jdbc:mysql://localhost:3306/product_management?serverTimezone=Asia/Tokyo";
	private static final String USER = "root";
	private static final String PASSWORD = "17610610tk";
	
	public static Connection getConnection() throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			return DriverManager.getConnection(URL, USER, PASSWORD);
		} catch (ClassNotFoundException e) {
			throw new SQLException("JDBCドライバが見つかりません：" + e.getMessage());
		}
	}

}
