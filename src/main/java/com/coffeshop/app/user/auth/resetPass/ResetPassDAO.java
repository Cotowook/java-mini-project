package com.coffeshop.app.user.auth.resetPass;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.coffeshop.app.util.DBUtil;

public class ResetPassDAO {
	public void saveToken(String userId, String token) {
		String sql = "INSERT INTO password_reset_tokens (user_id, token, expiry_date) "
				+ "VALUES (?, ?, DATE_ADD(NOW(), INTERVAL 30 MINUTE))";

		try (Connection conn = DBUtil.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
			pstmt.setString(1, userId);
			pstmt.setString(2, token);
			pstmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getUserIdByToken(String token) {
	    String sql = "SELECT user_id FROM password_reset_tokens "
	               + "WHERE token = ? "
	               + "AND is_used = 0 "
	               + "AND created_at >= DATE_SUB(NOW(), INTERVAL 30 MINUTE)";

	    try (Connection conn = DBUtil.getConnection(); 
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {
	        
	        pstmt.setString(1, token.trim());
	        
	        try (ResultSet rs = pstmt.executeQuery()) {
	            if (rs.next()) {
	                String userId = rs.getString("user_id");
	                return userId;
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	public boolean updatePassword(String userId, String newPassword, String token) {
		String updatePwdSql = "UPDATE users SET password = ? WHERE user_id = ?";
		String updateTokenSql = "UPDATE password_reset_tokens SET is_used = 1 WHERE token = ?";

		Connection conn = null;
		try {
			conn = DBUtil.getConnection();
			conn.setAutoCommit(false); 

			try (PreparedStatement pstmt1 = conn.prepareStatement(updatePwdSql)) {
				pstmt1.setString(1, newPassword);
				pstmt1.setString(2, userId);
				pstmt1.executeUpdate();
			}

			try (PreparedStatement pstmt2 = conn.prepareStatement(updateTokenSql)) {
				pstmt2.setString(1, token);
				pstmt2.executeUpdate();
			}

			conn.commit(); 
			return true;
		} catch (Exception e) {
			if (conn != null)
				try {
					conn.rollback();
				} catch (Exception ex) {
				} 
			e.printStackTrace();
			return false;
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (Exception e) {
				}
		}
	}
}
