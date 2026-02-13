package com.coffeshop.app.product.cart;

import java.sql.Connection;
import java.util.List;

import com.coffeshop.app.util.DBUtil;

public class CartService {
	private CartDAO dao = new CartDAO();

	public int addCart(String userId, int prodId, String option) {
		int result = 0;
		Connection conn = null;
		try { 
			conn = DBUtil.getConnection();
			conn.setAutoCommit(false); 

			List<CartDTO> list = dao.getCartById(conn, userId);

			CartDTO dto = null;
			for (CartDTO item : list) {  
				if (item.getProd_id() == prodId && item.getIce_hot().equals(option)) {
					dto = item;
					break;
				}
			}

			if (dto != null) {  
				dto.setQuantity(dto.getQuantity() + 1);
				result = dao.increaseQuantity(conn, dto.getCart_id());
			} else {  
				CartDTO newItem = new CartDTO();
				newItem.setUser_id(userId);
				newItem.setProd_id(prodId);
				newItem.setIce_hot(option);
				newItem.setQuantity(1); 
				result = dao.createCart(conn, newItem);
			}
			conn.commit(); 
		} catch (Exception e) {
	        e.printStackTrace();
	        if (conn != null) {
	            try { conn.rollback(); } catch (Exception re) {
	                re.printStackTrace();
	            }
	        }
	        result = 0;
	    } finally {
	        if (conn != null) {
	            try { conn.close(); } catch (Exception e) {}
	        }
	    }
	    return result;
	}
	
	public List<CartDTO> getCartList(String userId){
		List<CartDTO> ar = null;
		
		try(Connection conn = DBUtil.getConnection()){
			ar = dao.getCartById(conn, userId);
			return ar;
		} catch(Exception e) {
			e.printStackTrace();
		}
		return ar;
	}
	
	
	public int getCartItemQuantity(int cartId) { 
	    try (Connection conn = DBUtil.getConnection()) {
	        return dao.getQuantity(conn, cartId); 
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}

	public int updateCartQuantity(int cartId, int amount) {
	    try (Connection conn = DBUtil.getConnection()) {
	        return dao.updateQuantity(conn, cartId, amount); 
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}

	public int deleteCartItem(int cartId) {
	    try (Connection conn = DBUtil.getConnection()) {
	        return dao.deleteItem(conn, cartId);
	    } catch (Exception e) {
	        e.printStackTrace();
	        return 0;
	    }
	}
	
	
}
