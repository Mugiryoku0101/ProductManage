package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Category;
import util.DBConnection;

public class CategoryDAO {
	
	public List<Category> getAllCategories() throws SQLException, ClassNotFoundException {
		List<Category> categories = new ArrayList<>();
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			conn = DBConnection.getConnection();
			
			String sql = "SELECT id, category_name FROM categories ORDER BY id";
			pstmt = conn.prepareStatement(sql);
			
			rs = pstmt.executeQuery();
			
			while (rs.next()) {
				Category category = new Category();
				category.setCategoryId(rs.getInt("id"));
				category.setCategoryName(rs.getString("category_name"));
				categories.add(category);
			}
			
		} finally {
			if (rs != null) {
				try {
					rs.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (pstmt != null) {
				try {
					pstmt.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			if (conn != null) {
				DBConnection.closeConnection(conn);
			}
		}
		
		return categories;
	}
	
	public String getCategoryNameById(int categoryId) throws SQLException, ClassNotFoundException {
		String categoryName = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		
		try {
			conn = DBConnection.getConnection();
			String sql = "SELECT category_name FROM categories WHERE id = ?";
			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, categoryId);
			
			rs = pstmt.executeQuery();
			
			if (rs.next()) {
				categoryName = rs.getString("category_name");
			}
		} finally {
			if (rs != null) rs.close();
			if (pstmt != null) pstmt.close();
			if (conn != null) DBConnection.closeConnection(conn);
		}
		
		return categoryName;
	}
}
