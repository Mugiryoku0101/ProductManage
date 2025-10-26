package loginlogout.servlet;


import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import loginlogout.model.User;
import loginlogout.util.SessionUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(jakarta.servlet.http.HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		
		if (SessionUtil.isLoggedIn(request)) {
			response.sendRedirect(request.getContextPath() + "/home");
			return;
		}
		
		request.getRequestDispatcher("/login.jsp").forward(request, response);
	}
	
	protected void doPost(jakarta.servlet.http.HttpServletRequest request, jakarta.servlet.http.HttpServletResponse response)
	throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		
		String userId = request.getParameter("userId");
		String password = request.getParameter("password");
		
		if (userId == null || userId.trim().isEmpty() ||
				password == null || password.trim().isEmpty()) {
			
			request.setAttribute("errorMessage", "ユーザーIDとパスワードを入力してください。");
			request.getRequestDispatcher("/login.jsp").forward(request,  response);
			return;
		}
		
		if (authenticateUser(userId, password)) {
			
			User user = new User(userId, getUserName(userId), password);
			
			SessionUtil.setUser(request,  user);
			
			System.out.println("ログイン成功：" + userId);
			
			response.sendRedirect(request.getContextPath() + "/home");
			
		} else {
			request.setAttribute("errorMessage", "ユーザーIDまたはパスワードが正しくありません。");
			request.getRequestDispatcher("/login.jsp").forward(request, response);
		}
	}
	
	private String getUserName(String userId) {
		switch (userId) {
		case "admin":
			return "管理者";
		case "user1":
			return "ユーザー1";
		case "test":
			return "テストユーザー";
		default:
			return userId;
		}
	}

	private boolean authenticateUser(String userId, String password) {
		if ("admin".equals(userId) && "password".equals(password)) return true;
		if ("user1".equals(userId) && "pass123".equals(password)) return true;
		if ("test".equals(userId) && "test".equals(password)) return true;
		return false;
	}
	}
