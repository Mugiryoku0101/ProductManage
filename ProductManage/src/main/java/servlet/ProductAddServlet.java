package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.CategoryDAO;
import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Category;
import model.Product;

@WebServlet("/productAdd")
public class ProductAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ProductDAO productDAO;
	private CategoryDAO categoryDAO;
	
	@Override
	public void init() throws ServletException {
		super.init();
		productDAO = new ProductDAO();
		categoryDAO = new CategoryDAO();
	}
	
	@Override
	protected void doPost(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		List<String> errors = new ArrayList<>();
		
		String productName = request.getParameter("productName");
		String priceStr = request.getParameter("price");
		String stockStr = request.getParameter("stock");
		String categoryIdStr = request.getParameter("categoryId");
		
		if (productName == null || productName.trim().isEmpty()) {
			errors.add("商品名を入力してください。");
		} else if (productName.length() > 200) {
			errors.add("商品名は200文字以内で入力してください。");
		}
		
		int price = 0;
		if (priceStr == null || priceStr.trim().isEmpty()) {
			errors.add("価格を入力してください。");
		} else {
			try {
				price = Integer.parseInt(priceStr);
				if (price < 0) {
					errors.add("価格は0以上の値を入力してください。");
				}
			} catch (NumberFormatException e) {
				errors.add("価格は数値で入力してください。");
			}
		}
		
		int stock = 0;
		if (stockStr == null || stockStr.trim().isEmpty()) {
			errors.add("在庫数を入力してください。");
		} else {
			try {
				stock = Integer.parseInt(stockStr);
				if (stock < 0) {
					errors.add("在庫数は0以上の値を入力してください。");
				}
			} catch (NumberFormatException e) {
				errors.add("在庫数は数値で入力してください。");
			}
		}
		
		int categoryId = 0;
		if (categoryIdStr == null || categoryIdStr.trim().isEmpty()) {
			errors.add("カテゴリを選択してください。");
		} else {
			try {
				categoryId = Integer.parseInt(categoryIdStr);
			} catch (NumberFormatException e) {
				errors.add("カテゴリの値が不正です。");
			}
		}
		
		if (!errors.isEmpty()) {
			request.setAttribute("errors", errors);
			
			request.setAttribute("productName", productName);
			request.setAttribute("price", priceStr);
			request.setAttribute("stock", stockStr);
			request.setAttribute("categoryId", categoryIdStr);
			
			try {
				List<Category> categoryList = categoryDAO.getAllCategories();
				request.setAttribute("categoryList", categoryList);
			} catch (SQLException | ClassNotFoundException e) {
				e.printStackTrace();
			}
			
			request.getRequestDispatcher("/jsp/productRegister.jsp").forward(request, response);
			return;
		}
		
		try {
			Product product = new Product();
			product.setProductName(productName.trim());
			product.setPrice(price);
			product.setStock(stock);
			product.setCategoryId(categoryId);
			
			boolean success = productDAO.addProduct(product);
			
			if (success) {
				response.sendRedirect(request.getContextPath() + "/products?success=true");
			} else {
				errors.add("商品の登録に失敗しました。");
				request.setAttribute("errors", errors);
				
				request.setAttribute("productName", productName);
				request.setAttribute("price", priceStr);
				request.setAttribute("stock", stockStr);
				request.setAttribute("categoryId", categoryIdStr);
				
				List<Category> categoryList = categoryDAO.getAllCategories();
				request.setAttribute("categoryList", categoryList);
				
				request.getRequestDispatcher("/jsp/productRegister.jsp").forward(request, response);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			errors.add("データベースエラーが発生しました：" + e.getMessage());
			request.setAttribute("errors", errors);
			
			request.setAttribute("productName", productName);
			request.setAttribute("price", priceStr);
			request.setAttribute("stock", stockStr);
			request.setAttribute("categoryId", categoryIdStr);
			
			try {
				List<Category> categoryList = categoryDAO.getAllCategories();
				request.setAttribute("categoryList", categoryList);
			} catch (SQLException | ClassNotFoundException ex) {
				ex.printStackTrace();
			}
			
			request.getRequestDispatcher("/jsp/productRegister.jsp").forward(request, response);
		
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			errors.add("データベースドライバーが見つかりません：" + e.getMessage());
			request.setAttribute("errors", errors);
			request.getRequestDispatcher("/jsp/productRegister.jsp").forward(request, response);
		}
	}
	
	@Override
	protected void doGet(HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
	throws ServletException, IOException {
		response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED,
				"GETメソッドは許可されてません。");
	}
}
