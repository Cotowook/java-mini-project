package com.coffeshop.app.product.menu;

import java.sql.Connection;
import java.util.List;

import com.coffeshop.app.product.ProductDAO;
import com.coffeshop.app.product.ProductDTO;
import com.coffeshop.app.product.ProductService;
import com.coffeshop.app.util.DBUtil;

public class MenuService implements ProductService{
	private MenuDAO menuDAO = new MenuDAO();
	
	@Override
	public List<ProductDTO> getList() {
		try(Connection conn = DBUtil.getConnection()){
			List<ProductDTO> ar = menuDAO.getList(conn);
			
			if(ar.size()>0) return ar;
		} catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int insert(ProductDTO productDTO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int update(ProductDTO productDTO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int delete(ProductDTO productDTO) throws Exception {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public ProductDTO getDetail(ProductDTO productDTO) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}
	
}
