package com.coffeshop.app.product.cart;

import com.coffeshop.app.product.ProductDTO;

public class CartDTO extends ProductDTO {
	private int cart_id;
	private String user_id;
	private int prod_id;
	private int quantity;
	private String ice_hot;
	
	public int getProd_id() {
		return prod_id;
	}
	public void setProd_id(int prod_id) {
		this.prod_id = prod_id;
	}
	public int getCart_id() {
		return cart_id;
	}
	public void setCart_id(int cart_id) {
		this.cart_id = cart_id;
	}
	public String getUser_id() {
		return user_id;
	}
	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getIce_hot() {
		return ice_hot;
	}
	public void setIce_hot(String ice_hot) {
		this.ice_hot = ice_hot;
	}
	
	
}
