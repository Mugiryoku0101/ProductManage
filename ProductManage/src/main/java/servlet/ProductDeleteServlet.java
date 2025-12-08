package servlet;

import java.io.IOException;
import java.sql.SQLException;

import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Product;

@WebServlet("/productDelete")
public class ProductDeleteServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ProductDAO productDAO;
	
	@Override
	public void init() throws ServletException {
		super.init();
		productDAO = new ProductDAO();
	}
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		String productIdStr = request.getParameter("id");
		
		if (productIdStr == null || productIdStr.trim().isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/products?error=invalid_id");
			return;
		}
		
		try {
			int productId = Integer.parseInt(productIdStr);
			
			Product product = productDAO.getProductById(productId);
			
			if(product == null) {
				response.sendRedirect(request.getContextPath() + "/products?error=not_found");
				return;
			}
			
			request.setAttribute("product", product);
			
			request.getRequestDispatcher("/jsp/productDeleteConfirm.jsp").forward(request, response);
			
		} catch (NumberFormatException e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/products?error=invalid_id");
			
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "データベースエラーが発生しました: " + e.getMessage());
			request.getRequestDispatcher("/jsp/productList.jsp").forward(request, response);
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "データベースドライバーが見つかりません: " + e.getMessage());
			request.getRequestDispatcher("/jsp/productList.jsp").forward(request, response);
		}
	}
	
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		String productIdStr = request.getParameter("productId");
		
		if (productIdStr == null || productIdStr.trim().isEmpty()) {
			response.sendRedirect(request.getContextPath() + "/products?error=invalid_id");
			return;
		}
		
		try {
			int productId = Integer.parseInt(productIdStr);
			
			boolean success = productDAO.deleteProduct(productId);
			
			if (success) {
				response.sendRedirect(request.getContextPath() + "/products?deleteSuccess=true");
			} else {
				response.sendRedirect(request.getContextPath() + "/products?error=delete_failed");
			}
			
		} catch (NumberFormatException e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/products?error=invalid_id");
			
		} catch (SQLException e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/products?error=db_error&message=" + e.getMessage());
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			response.sendRedirect(request.getContextPath() + "/products?error=driver_not_found");
		}
	}
}
