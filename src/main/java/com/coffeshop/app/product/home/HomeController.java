package com.coffeshop.app.product.home;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.coffeshop.app.product.ProductDTO;
import com.coffeshop.app.product.ProductService;
import com.coffeshop.app.product.menu.MenuService;

@WebServlet("/main")
public class HomeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public HomeController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		MenuService menuService = new MenuService();
		List<ProductDTO> list = menuService.getList();
		
		request.setAttribute("menu", list);
		request.getRequestDispatcher("/WEB-INF/views/common/index.jsp").forward(request, response);
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
