package loginlogout.servlet;


import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import loginlogout.model.User;
import loginlogout.util.SessionUtil;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		
		if (!SessionUtil.isLoggedIn(request)) {
			request.setAttribute("errorMessage", "セッションが無効です。ログインしてください。");
			request.getRequestDispatcher("/error.jsp").forward(request, response);
			return;
		}
		
		User user = SessionUtil.getUser(request);
		request.setAttribute("user", user);
		
		request.getRequestDispatcher("/home.jsp").forward(request, response);
	}
}