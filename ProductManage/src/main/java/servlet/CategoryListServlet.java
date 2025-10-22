package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.dao.CategorybakDAO;
import model.entity.CategoryBean;

@WebServlet("/CategoryListServlet")
public class CategoryListServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		
		try {
			CategorybakDAO categoryDAO = new CategorybakDAO();
			
			List<CategoryBean> categoryList = categoryDAO.getAllCategories();
			
			request.setAttribute("categoryList", categoryList);
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("/category-list.jsp");
			dispatcher.forward(request, response);
		
		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage", "データベース接続エラーが発生しました：" + e.getMessage());
			
			RequestDispatcher dispatcher = request.getRequestDispatcher("/category-list.jsp");
			dispatcher.forward(request, response);
		}
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		doGet(request, response);
	}
}
