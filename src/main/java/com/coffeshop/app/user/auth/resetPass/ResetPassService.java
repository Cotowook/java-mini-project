package com.coffeshop.app.user.auth.resetPass;

import java.util.UUID;
import com.coffeshop.app.util.MailUtil;

public class ResetPassService {
	private ResetPassDAO dao = new ResetPassDAO();
	private MailUtil mailUtil = new MailUtil();

	public boolean sendResetEmail(String userId, String email) {
		try {
			String token = UUID.randomUUID().toString();

			dao.saveToken(userId, token);

			String resetLink = "http://localhost:8080/auth/reset-password?token=" + token;

			mailUtil.sendResetLink(email, resetLink);

			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public String validateToken(String token) {
		if (token == null || token.trim().isEmpty()) {
			return null;
		}
		return dao.getUserIdByToken(token);
	}

	public boolean resetPassword(String userId, String newPassword, String token) {
		if (userId == null || newPassword == null || token == null) {
			return false;
		}
		return dao.updatePassword(userId, newPassword, token);
	}
}