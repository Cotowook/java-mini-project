package com.coffeshop.app.product;

import java.util.List;

public interface ProductService {
	public List<ProductDTO> getList() throws Exception;

	public int insert(ProductDTO productDTO) throws Exception;

	public int update(ProductDTO productDTO) throws Exception;

	public int delete(ProductDTO productDTO) throws Exception;

	public ProductDTO getDetail(ProductDTO productDTO) throws Exception;
}
