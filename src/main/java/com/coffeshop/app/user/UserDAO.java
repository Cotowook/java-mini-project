package com.coffeshop.app.user;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
	public List<UserDTO> getList(Connection conn) throws Exception {
		String sql = "SELECT * FROM products";

		PreparedStatement pstmt = conn.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();

		List<UserDTO> ar = new ArrayList<UserDTO>();
		while (rs.next()) {
			UserDTO dto = new UserDTO();

			dto.setUser_id(rs.getString("user_id"));
			dto.setName(rs.getString("name"));
			dto.setPassword(rs.getString("password"));
			dto.setRole(rs.getString("role"));

			ar.add(dto);
		}

		return ar;
	}

	public UserDTO getUserById(Connection conn, String user_id) throws Exception{
		String sql = "SELECT * FROM users WHERE user_id = ?";

			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, user_id);
			ResultSet rs = pstmt.executeQuery();

			if (rs.next()) {
				UserDTO userDTO = new UserDTO();
				userDTO.setUser_id(rs.getString("user_id"));
				userDTO.setName(rs.getString("name"));
				userDTO.setPassword(rs.getString("password"));
				userDTO.setRole(rs.getString("role"));

				return userDTO;
			}
		return null;
	}

	public int insert(Connection conn, UserDTO userDTO) throws Exception {
		return 0;
	}

	public int update(Connection conn, UserDTO userDTO) throws Exception {
		return 0;
	}

	public int delete(Connection conn, UserDTO userDTO) throws Exception {
		return 0;
	}
}
