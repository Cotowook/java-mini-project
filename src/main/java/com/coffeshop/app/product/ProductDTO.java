package com.coffeshop.app.product;

public class ProductDTO {
	private int prod_id;
	private String name;
	private int price;
	private String category;
	private String image_path;
	
	public String getIsHot() {
	    String cleanCategory = (category != null) ? category.trim() : "";

	    if ("Dessert".equalsIgnoreCase(cleanCategory)) {
	        return "N";
	    }

	    if (name != null && (name.contains("에이드") || name.contains("쉐이크"))) {
	        return "N";
	    }

	    return "Y";
	}

	public String getIsIced() {
	    String cleanCategory = (category != null) ? category.trim() : "";

	    if ("Dessert".equalsIgnoreCase(cleanCategory)) {
	        return "N";
	    }

	    if (name != null && (name.contains("에이드") || name.contains("쉐이크"))) {
	        return "Y";
	    }
	    
	    if (name != null && name.contains("말차라떼")) {
	        return "N";
	    }

	    return "Y";
	}

    public String getDescription() {
        return "Brew & Bean만의 특별한 레시피로 만든 " + this.name + "입니다.";
    }
	
	
	public ProductDTO() {}

	
	public int getProd_id() {
		return prod_id;
	}

	public void setProd_id(int prod_id) {
		this.prod_id = prod_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getImage_path() {
		return image_path;
	}

	public void setImage_path(String image_path) {
		this.image_path = image_path;
	}
	
}
