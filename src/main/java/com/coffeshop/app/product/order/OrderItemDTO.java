package com.coffeshop.app.product.order;

import com.coffeshop.app.product.ProductDTO;

public class OrderItemDTO extends ProductDTO {
    private int itemId;
    private int orderId;
    private int quantity;
    private String iceHot;
    
	public int getItemId() {
		return itemId;
	}
	public void setItemId(int itemId) {
		this.itemId = itemId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public String getIceHot() {
		return iceHot;
	}
	public void setIceHot(String iceHot) {
		this.iceHot = iceHot;
	}
    
}
