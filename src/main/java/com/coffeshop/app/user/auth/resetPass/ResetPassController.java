package com.coffeshop.app.user.auth.resetPass;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({"/auth/find-password", "/auth/find-password-view", "/auth/reset-password", "/reset-password-form"})
public class ResetPassController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ResetPassController() {
        super();
    }

    private ResetPassService service = new ResetPassService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        
        if (path.equals("/auth/find-password-view")) {
            request.getRequestDispatcher("/WEB-INF/views/auth/findPassword.jsp").forward(request, response);
            return;
        } else if(path.equals("/auth/reset-password")) {
            String token = request.getParameter("token");
            String userId = service.validateToken(token);

            if (userId != null) {
                request.setAttribute("token", token);
                request.setAttribute("userId", userId);
                request.getRequestDispatcher("/WEB-INF/views/auth/resetForm.jsp").forward(request, response);
                return;
            } else {
                response.sendRedirect(request.getContextPath() + "/login?error=invalid_token");
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();

        if (path.equals("/auth/find-password")) {
            String userId = request.getParameter("userId");
            String email = request.getParameter("email");

            boolean success = service.sendResetEmail(userId, email);
            
            if (success) {
                response.sendRedirect(request.getContextPath() + "/login?msg=email_sent");
            } else {
                response.sendRedirect(request.getContextPath() + "/auth/find-password-view?error=fail");
            }

        } else if (path.equals("/auth/reset-password")) {
            String token = request.getParameter("token");
            String userId = request.getParameter("userId");
            String newPassword = request.getParameter("newPassword");

            boolean success = service.resetPassword(userId, newPassword, token);

            if (success) {
                response.sendRedirect(request.getContextPath() + "/login?msg=reset_success");
            } else {
                response.sendRedirect(request.getContextPath() + "/login?error=reset_fail");
            }
        }
    }

}
