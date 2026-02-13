package com.coffeshop.app.user.auth;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.UUID;

import com.coffeshop.app.user.UserDTO;
import com.coffeshop.app.user.UserService;
import com.coffeshop.app.util.ConfigLoader;

@WebServlet({"/login", "/logout"})
public class AuthController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UserService service = new UserService();

	public AuthController() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String url = request.getRequestURI();
		url = url.substring(url.lastIndexOf("/"));

		switch (url) {
		case "/login":
			String clientId = ConfigLoader.getClientId();
		    String redirectUri = "http://localhost:8080/naverLogin";
		    String state = OAuthStateUtil.generateState(request);
		    String naverAuthUrl = "https://nid.naver.com/oauth2.0/authorize?response_type=code"
		                        + "&client_id=" + clientId
		                        + "&redirect_uri=" + redirectUri
		                        + "&state=" + state
		    					+ "&auth_type=reauthenticate";
		    
		    request.setAttribute("naverUrl", naverAuthUrl);
			request.getRequestDispatcher("/WEB-INF/views/common/login.jsp").forward(request, response);
			break;
		case "/logout":
			HttpSession session = request.getSession();
			session.invalidate();

			response.sendRedirect(request.getContextPath() + "/main");
			break;
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String url = request.getRequestURI();
		url = url.substring(url.lastIndexOf("/"));
		HttpSession session = request.getSession();

		switch (url) {
		case "/login":
			String userId = request.getParameter("id");
			String password = request.getParameter("password");

			int result = service.checkLogin(userId, password);

			if (result == 1) {
				UserDTO user = service.getDetail(userId);
				user.setPassword("");

				session.setAttribute("user", user);

				response.sendRedirect(request.getContextPath() + "/main");
				return;
			} else {
				request.setAttribute("errMsg", "아이디 또는 비밀번호를 확인하세요.");
				request.getRequestDispatcher("/WEB-INF/views/common/login.jsp").forward(request, response);
				return;
			}
		default:
			response.sendRedirect(request.getContextPath() + "/main");
			break;
		}

	}

}
