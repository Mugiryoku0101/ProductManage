package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	private static final String DB_URL = "jdbc:mysql://localhost:3306/product_management";
	private static final String DB_USER = "root";
	private static final String DB_PASSWORD = "17610610tk";
	
	private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
	
	
	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		Class.forName(DRIVER_CLASS);
		
		return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
	}
	
	public static void closeConnection(Connection conn) {
		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				System.out.println("接続のクローズに失敗しました：" + e.getMessage());
			}
		}
	}
}
