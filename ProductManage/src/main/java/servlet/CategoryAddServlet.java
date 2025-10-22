package servlet;

import java.io.IOException;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.dao.CategoryDAO;

//@WebServlet("/category/add")
@WebServlet("/CategoryAddServlet")
public class CategoryAddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("category-add.jsp").forward(request, response);
	}

	private String validateCategoryName(String categoryName) {
		if (categoryName == null || categoryName.trim().isEmpty()) {
			return "カテゴリ名を入力してください。";
		}
		
		String trimmedName = categoryName.trim();
		
		if (trimmedName.length() < 1) {
			return "カテゴリ名は1文字以上で入力してください。";
		}
		
		if (trimmedName.length() > 100) {
			return "カテゴリ名は100文字以内で入力してください。";
		}
		
		return null;
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
		throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=UTF-8");
		System.out.println("1");
		try {
			String categoryName = request.getParameter("categoryName");

			String validationError = validateCategoryName(categoryName);
			if (validationError != null) {
				request.setAttribute("errorMessage", validationError);
				request.setAttribute("categoryName", categoryName);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/category-add.jsp");
				dispatcher.forward(request, response);
				return;
			}

			CategoryDAO categoryDAO = new CategoryDAO();
			boolean isSuccess = categoryDAO.addCategory(categoryName.trim());

			if (isSuccess) {
				response.sendRedirect("CategoryListServlet");
			} else {
				request.setAttribute("errorMessage", "カテゴリーの登録に失敗しました。");
				request.setAttribute("categoryName", categoryName);
				RequestDispatcher dispatcher = request.getRequestDispatcher("/category-add.jsp");
				dispatcher.forward(request, response);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			request.setAttribute("errorMessage",
					"データベースエラーが発生しました：" + e.getMessage());
			RequestDispatcher dispatcher = request.getRequestDispatcher("/category-add.jsp");
			dispatcher.forward(request, response);

		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("errorMessage",
					"予測しないエラーが発生しました：" + e.getMessage());
			RequestDispatcher dispatcher = request.getRequestDispatcher("/category-add.jsp");
			dispatcher.forward(request, response);
		}

	}

}
