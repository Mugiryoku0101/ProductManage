package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.entity.CategoryBean;

public class CategoryDAO {
	
	public List<CategoryBean> getAllCategories() throws SQLException {
		List<CategoryBean> categoryList =new ArrayList<>();
		
		String sql = "SELECT id, category_name FROM categories ORDER BY id";
		
		try (Connection conn = ConnectionManager.getConnection();
				PreparedStatement pstmt =conn.prepareStatement(sql);
				ResultSet rs = pstmt.executeQuery()) {
			
			while (rs.next()) {
				int categoryId = rs.getInt("id");
				String categoryName = rs.getString("category_name");
				
				CategoryBean category =new CategoryBean(categoryId, categoryName);
				categoryList.add(category);
			}
		} catch (SQLException e) {
			System.out.println("カテゴリ情報の取得に失敗しました：" + e.getMessage());
			throw e;
		}
		
		return categoryList;
	}
	
	
	public boolean addCategory(String categoryName) throws SQLException {
		String sql = "INSERT INTO categories (category_name) VALUES (?)";
		
		try (Connection conn =ConnectionManager.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setString(1, categoryName);
			
			int rowsAffected =pstmt.executeUpdate();
			
			return rowsAffected > 0;
		
		} catch (SQLException e) {
			System.out.println("カテゴリーの追加に失敗しました：" + e.getMessage());
			throw e;
		}
	}
	

	
	public CategoryBean getCategoryById(int categoryId) throws SQLException {
		String sql = "SELECT id, category_name FROM categories WHERE id = ?";
		
		try (Connection conn = ConnectionManager.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setInt(1, categoryId);
			
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					int id = rs.getInt("id");
					String name = rs.getString("category_name");
					return new CategoryBean(id, name);
				}
			}
		} catch (SQLException e) {
			System.out.println("カテゴリー取得に失敗しました：" + e.getMessage());
			throw e;
		}
		
		return null;
	}
	
	
	
	public boolean isDuplicateCategoryName(String categoryName) throws SQLException {
		String sql = "SELECT COUNT(*) FROM categories WHERE category_name = ?";
		
		try (Connection conn =ConnectionManager.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setString(1, categoryName);
			
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1) > 0;
				}
			}
		} catch (SQLException e) {
			System.out.println("重複チェックに失敗しました：" + e.getMessage());
			throw e;
		}
		
		return false;
	}

}
