package loginlogout.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import loginlogout.model.User;

public class SessionUtil {
	
	public static final String SESSION_USER = "loginUser";
	
	public static void setUser(HttpServletRequest request, User user) {
		HttpSession session =request.getSession(true);
		session.setAttribute(SESSION_USER,  user);
	}
	
	public static User getUser(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session == null) {
			return null;
		}
		return (User) session.getAttribute(SESSION_USER);
	}
	
	public static boolean isLoggedIn(HttpServletRequest request) {
		return getUser(request) != null;
	}
	
	public static void invalidateSession(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}
	}
}
