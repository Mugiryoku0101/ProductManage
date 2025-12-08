package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.ProductDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Product;

@WebServlet({ "/products", "/productlist" })
public class ProductListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ProductDAO productDAO;

	@Override
	public void init() throws ServletException {
		super.init();
		productDAO = new ProductDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
	throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		try {
			List<Product> productList = productDAO.getAllProducts();
			
			request.setAttribute("productList", productList);
			
			String successMessage = request.getParameter("success");
			if (successMessage != null) {
				request.setAttribute("successMessage", "商品を正常に登録しました。");
			}
			
			request.getRequestDispatcher("/jsp/productList.jsp").forward(request, response);
			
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
		doGet(request, response);
	}
}
