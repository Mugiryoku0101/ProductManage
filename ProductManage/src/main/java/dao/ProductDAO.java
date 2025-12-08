package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Product;
import util.DBConnection;

public class ProductDAO {

	public List<Product> getAllProducts() throws SQLException, ClassNotFoundException {
		List<Product> products = new ArrayList<>();

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();

			String sql = "SELECT p.id, p.name, p.price, p.stock, " +
					"p.category_id, c.category_name " +
					"FROM products p " +
					"LEFT JOIN categories c ON p.category_id = c.id " +
					"ORDER BY p.id";

			pstmt = conn.prepareStatement(sql);

			rs = pstmt.executeQuery();

			while (rs.next()) {
				Product product = new Product();
				product.setProductId(rs.getInt("id"));
				product.setProductName(rs.getString("name"));
				product.setPrice(rs.getInt("price"));
				product.setStock(rs.getInt("stock"));
				product.setCategoryId(rs.getInt("category_id"));
				product.setCategoryName(rs.getString("category_name"));
				products.add(product);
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

		return products;
	}

	public boolean addProduct(Product product) throws SQLException, ClassNotFoundException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean result = false;

		try {
			conn = DBConnection.getConnection();

			String sql = "INSERT INTO products (name, price, stock, category_id)" +
					"VALUES (?, ?, ?, ?)";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, product.getProductName());
			pstmt.setInt(2, product.getPrice());
			pstmt.setInt(3, product.getStock());
			pstmt.setInt(4, product.getCategoryId());

			int rowsAffected = pstmt.executeUpdate();

			result = (rowsAffected > 0);

		} finally {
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

		return result;
	}

	public Product getProductById(int productId) throws SQLException, ClassNotFoundException {
		Product product = null;
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;

		try {
			conn = DBConnection.getConnection();

			String sql = "SELECT p.id, p.name, p.price, p.stock, " +
					"p.category_id, c.category_name " +
					"FROM products p " +
					"LEFT JOIN categories c ON p.category_id = c.id " +
					"WHERE p.id = ?";

			pstmt = conn.prepareStatement(sql);
			pstmt.setInt(1, productId);

			rs = pstmt.executeQuery();

			if (rs.next()) {
				product = new Product();
				product.setProductId(rs.getInt("id"));
				product.setProductName(rs.getString("name"));
				product.setPrice(rs.getInt("price"));
				product.setStock(rs.getInt("stock"));
				product.setCategoryId(rs.getInt("category_id"));
				product.setCategoryName(rs.getString("category_name"));
			}
		} finally {
			if (rs != null)
				rs.close();
			if (pstmt != null)
				pstmt.close();
			if (conn != null)
				DBConnection.closeConnection(conn);
		}

		return product;
	}

	public boolean deleteProduct(int productId) throws SQLException, ClassNotFoundException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean result = false;

		try {
			conn = DBConnection.getConnection();

			String sql = "DELETE FROM products WHERE id = ?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setInt(1, productId);

			int rowsAffected = pstmt.executeUpdate();

			result = (rowsAffected > 0);

		} finally {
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

		return result;
	}

	public boolean updateProduct(Product product) throws SQLException, ClassNotFoundException {
		Connection conn = null;
		PreparedStatement pstmt = null;
		boolean result = false;

		try {
			conn = DBConnection.getConnection();

			String sql = "UPDATE products SET name = ?, price = ?, stock = ?, category_id = ? WHERE id = ?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, product.getProductName());
			pstmt.setInt(2, product.getPrice());
			pstmt.setInt(3, product.getStock());
			pstmt.setInt(4, product.getCategoryId());
			pstmt.setInt(5, product.getProductId());

			int rowsAffected = pstmt.executeUpdate();

			result = (rowsAffected > 0);

		} finally {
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

		return result;
	}
}
