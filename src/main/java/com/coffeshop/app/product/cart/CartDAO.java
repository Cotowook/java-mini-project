package com.coffeshop.app.product.cart;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {
	public List<CartDTO> getCartById(Connection conn, String userId) throws Exception {
		String sql = "SELECT c.*, p.name, p.price, p.image_path " + "FROM carts c "
				+ "JOIN products p ON c.prod_id = p.prod_id " + "WHERE c.user_id = ?";

		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, userId);

		ResultSet rs = pstmt.executeQuery();
		List<CartDTO> ar = new ArrayList<CartDTO>();

		while (rs.next()) {
			CartDTO cartDTO = new CartDTO();
			cartDTO.setCart_id(rs.getInt("cart_id"));
			cartDTO.setUser_id(rs.getString("user_id"));
			cartDTO.setProd_id(rs.getInt("prod_id"));
			cartDTO.setQuantity(rs.getInt("quantity"));
			cartDTO.setIce_hot(rs.getString("ice_hot"));

			cartDTO.setName(rs.getString("name"));
			cartDTO.setPrice(rs.getInt("price"));
			cartDTO.setImage_path(rs.getString("image_path"));

			ar.add(cartDTO);
		}
		return ar;
	}

	public int createCart(Connection conn, CartDTO cartDTO) throws Exception {
		String sql = "INSERT INTO carts (user_id, prod_id, ice_hot) VALUES(?, ?, ?)";

		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, cartDTO.getUser_id());
		pstmt.setInt(2, cartDTO.getProd_id());
		pstmt.setString(3, cartDTO.getIce_hot());

		return pstmt.executeUpdate();
	}

	public int increaseQuantity(Connection conn, int cartId) throws Exception {
		String sql = "UPDATE carts SET quantity = quantity + 1 WHERE cart_id = ?";
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setInt(1, cartId);

		return pstmt.executeUpdate();
	}

	public int updateQuantity(Connection conn, int cartId, int amount) throws Exception {
		String sql = "UPDATE carts SET quantity = ? WHERE cart_id = ?";
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setInt(1, amount);
		pstmt.setInt(2, cartId);

		return pstmt.executeUpdate();
	}

	public int getQuantity(Connection conn, int cartId) throws Exception {
		String sql = "SELECT quantity FROM carts WHERE cart_id = ?";
		int quantity = 0;

		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setInt(1, cartId);
		ResultSet rs = pstmt.executeQuery();

		if (rs.next())
			quantity = rs.getInt("quantity");
		return quantity;
	}

	public int deleteItem(Connection conn, int cartId) throws Exception {
		String sql = "DELETE FROM carts WHERE cart_id = ?";

		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setInt(1, cartId);
		return pstmt.executeUpdate();
	}
}