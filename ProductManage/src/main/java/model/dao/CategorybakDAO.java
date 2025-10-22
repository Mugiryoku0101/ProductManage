package model.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.entity.CategoryBean;

public class CategorybakDAO {
	
	public List<CategoryBean> getAllCategories() throws SQLException {
		List<CategoryBean> categoryList = new ArrayList<>();
		
		String sql = "SELECT id, category_name FROM categories ORDER BY id";
		
		try (Connection conn = ConnectionManager.getConnection();
				PreparedStatement pstmt = conn.prepareStatement(sql);
						ResultSet rs = pstmt.executeQuery()) {
			
			while (rs.next()) {
				int categoryId = rs.getInt("id");
				String categoryName = rs.getString("category_name");
				
				CategoryBean category = new CategoryBean(categoryId, categoryName);
				categoryList.add(category);
			}
		} catch (SQLException e) {
			System.out.println("カテゴリ情報の取得に失敗しました：" + e.getMessage());
			throw e;
		}
		
		return categoryList;
	}

}
