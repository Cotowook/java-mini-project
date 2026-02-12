package com.coffeshop.app.product.menu;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.coffeshop.app.product.ProductDAO;
import com.coffeshop.app.product.ProductDTO;

public class MenuDAO implements ProductDAO {

	@Override
	public List<ProductDTO> getList(Connection conn) throws Exception {
		String sql = "SELECT * FROM products";

		PreparedStatement pstmt = conn.prepareStatement(sql);
		ResultSet rs = pstmt.executeQuery();

		List<ProductDTO> ar = new ArrayList<ProductDTO>();
		while (rs.next()) {
			ProductDTO productDTO = new ProductDTO();

			productDTO.setProd_id(rs.getInt("prod_id"));
			productDTO.setName(rs.getString("name"));
			productDTO.setPrice(rs.getInt("price"));
			productDTO.setCategory(rs.getString("category"));
			productDTO.setImage_path(rs.getString("image_path"));

			ar.add(productDTO);
		}
		return ar;
	}

	@Override
	public ProductDTO getDetail(Connection conn, ProductDTO productDTO) throws Exception {
		String sql = "SELECT * FROM products WHERE prod_id = ?";

		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setInt(1, productDTO.getProd_id());
		ResultSet rs = pstmt.executeQuery();

		if (rs.next()) {
			productDTO.setProd_id(rs.getInt("prod_id"));
			productDTO.setName(rs.getString("name"));
			productDTO.setPrice(rs.getInt("price"));
			productDTO.setCategory(rs.getString("category"));
			productDTO.setImage_path(rs.getString("image_path"));
		}
		return productDTO;
	}

	@Override
	public int insert(Connection conn, ProductDTO productDTO) throws Exception {
		String sql = "INSERT INTO products(prod_id, name, price, category, image_path) VALUES(0, ?, ?, ?, ?)";

		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setString(2, productDTO.getName());
		pstmt.setInt(3, productDTO.getProd_id());
		pstmt.setString(4, productDTO.getCategory());
		pstmt.setString(4, productDTO.getImage_path());
		
		return pstmt.executeUpdate();
	}

	@Override
	public int update(Connection conn, ProductDTO boardDTO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int delete(Connection conn, ProductDTO boardDTO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

}
