package com.coffeshop.app.user;

import java.sql.Connection;
import java.util.UUID;

import com.coffeshop.app.util.DBUtil;

public class UserService {
	private UserDAO dao = new UserDAO();

	public UserDTO getDetail(String user_id) {
		try (Connection conn = DBUtil.getConnection()) {
			return dao.getUserById(conn, user_id);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public int checkLogin(String id, String password) {
		try (Connection conn = DBUtil.getConnection()) {
			UserDTO user = dao.getUserById(conn, id);

			if (user == null) {
				return 0;
			}

			if (user.getPassword().equals(password)) {
				return 1;
			} else {
				return -1;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return -2;
		}
	}

	public UserDTO loginWithNaver(String email, String name) {
	    try (Connection conn = DBUtil.getConnection()) {
	        UserDTO user = dao.getUserById(conn, email);

	        if (user == null) {
	            user = new UserDTO();
	            user.setUser_id(email);
	            user.setName(name);
	            user.setPassword(UUID.randomUUID().toString()); 
	            
	            int result = dao.insert(conn, user); 
	            if (result > 0) return user; 
	        } else {
	            return user; 
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return null;
	}
	
	
}
