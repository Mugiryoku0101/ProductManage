package loginlogout.servlet;


import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import loginlogout.model.User;
import loginlogout.util.SessionUtil;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		processLogout(request, response);
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		processLogout(request, response);
	}
	
	private void processLogout(jakarta.servlet.http.HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {
		
		User user = SessionUtil.getUser(request);
		
		if (user != null) {
			System.out.println("ログアウト：" + user.getUserId());
		}
		
		SessionUtil.invalidateSession(request);
		
		request.setAttribute("message", "ログアウトしました。");
		
		request.getRequestDispatcher("/login.jsp").forward(request, response);
	}
}
