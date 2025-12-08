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

@WebServlet("/productEdit")
public class ProductEditServlet extends HttpServlet {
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
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");

		String idStr = request.getParameter("id");

		if (idStr == null || idStr.trim().isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/products?error=invalid_id");
			return;
		}

		try {
			int id = Integer.parseInt(idStr);

			Product product = productDAO.getProductById(id);

			if (product == null) {
				response.sendRedirect(request.getContextPath() + "/products?error=not_found");
				return;
			}

			List<Category> categoryList = categoryDAO.getAllCategories();

			request.setAttribute("product", product);
			request.setAttribute("categoryList", categoryList);

			request.getRequestDispatcher("/jsp/productEdit.jsp").forward(request, response);

		} catch (NumberFormatException e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/products?error=invalid_id");

		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "データベースエラーが発生しました：" + e.getMessage());
			request.getRequestDispatcher("/jsp/productList.jsp").forward(request, response);

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "データベースドライバーが見つかりません：" + e.getMessage());
			request.getRequestDispatcher("/jsp/productList.jsp").forward(request, response);
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");

		List<String> errors = new ArrayList<>();

		String idStr = request.getParameter("id");
		String name = request.getParameter("name");
		String priceStr = request.getParameter("price");
		String stockStr = request.getParameter("stock");
		String categoryIdStr = request.getParameter("categoryId");

		int id = 0;
		if (idStr == null || idStr.trim().isEmpty()) {
			errors.add("商品IDが指定されていません。");
		} else {
			try {
				id = Integer.parseInt(idStr);
			} catch (NumberFormatException e) {
				errors.add("商品IDが不正です。");
			}
		}

		if (name == null || name.trim().isEmpty()) {
			errors.add("商品名を入力してください。");
		} else if (name.length() > 100) {
			errors.add("商品名は100文字以内で入力してください。");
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
				errors.add("在庫数は0以上の値を入力してください。");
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

			Product product = new Product();
			product.setProductId(id);
			product.setProductName(name);
			product.setPrice(price);
			product.setStock(stock);
			product.setCategoryId(categoryId);

			request.setAttribute("product", product);

			try {
				List<Category> categoryList = categoryDAO.getAllCategories();
				request.setAttribute("categoryList", categoryList);
			} catch (SQLException | ClassNotFoundException e) {
				e.printStackTrace();
			}

			request.getRequestDispatcher("/jsp/productEdit.jsp").forward(request, response);
			return;
		}

		try {
			Product product = new Product();
			product.setProductId(id);
			product.setProductName(name.trim());
			product.setPrice(price);
			product.setStock(stock);
			product.setCategoryId(categoryId);

			boolean success = productDAO.updateProduct(product);

			if (success) {
				response.sendRedirect(request.getContextPath() + "/products?updateSuccess=true");
			} else {
				errors.add("商品の更新に失敗しました。");
				request.setAttribute("errors", errors);
				request.setAttribute("product", product);

				List<Category> categoryList = categoryDAO.getAllCategories();
				request.setAttribute("categoryList", categoryList);

				request.getRequestDispatcher("/jsp/productEdit.jsp").forward(request, response);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			errors.add("データベースエラーが発生しました：" + e.getMessage());
			request.setAttribute("errors", errors);

			Product product = new Product();
			product.setProductId(id);
			product.setProductName(name);
			product.setPrice(price);
			product.setStock(stock);
			product.setCategoryId(categoryId);
			request.setAttribute("product", product);

			try {
				List<Category> categoryList = categoryDAO.getAllCategories();
				request.setAttribute("categoryList", categoryList);
			} catch (SQLException | ClassNotFoundException ex) {
				ex.printStackTrace();
			}

			request.getRequestDispatcher("/jsp/productEdit.jsp").forward(request, response);

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			errors.add("データベースドライバーが見つかりません：" + e.getMessage());
			request.setAttribute("errors", errors);
			request.getRequestDispatcher("/jsp/productEdit.jsp").forward(request, response);
		}
	}

}
