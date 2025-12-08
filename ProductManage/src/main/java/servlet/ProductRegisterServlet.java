package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.CategoryDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import model.Category;

@WebServlet("/productRegister")
public class ProductRegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private CategoryDAO categoryDAO;
	
	@Override
	public void init() throws ServletException {
		super.init();
		categoryDAO = new CategoryDAO();
	}
	
	@Override
	protected void doGet(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
	throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		try {
			List<Category> categoryList = categoryDAO.getAllCategories();
			
			request.setAttribute("categoryList", categoryList);
			
			request.getRequestDispatcher("/jsp/productRegister.jsp").forward(request, response);
			
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "データベースエラーが発生しました：" + e.getMessage());
			request.getRequestDispatcher("/jsp/productRegister.jsp").forward(request, response);
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "データベースドライバーが見つかりません：" + e.getMessage());
			request.getRequestDispatcher("/jsp/productRegister.jsp").forward(request, response);
		}
	}
}