package com.coffeshop.app.product;

import java.sql.Connection;
import java.util.List;

public interface ProductDAO {
	public List<ProductDTO> getList(Connection conn) throws Exception;
	
	public ProductDTO getDetail(Connection conn, ProductDTO productDTO) throws Exception;

	public int insert(Connection conn, ProductDTO boardDTO) throws Exception;
	
	public int update(Connection conn, ProductDTO boardDTO) throws Exception;
	
	public int delete(Connection conn, ProductDTO boardDTO) throws Exception;
}
