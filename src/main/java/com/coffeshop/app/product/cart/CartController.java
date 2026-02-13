package com.coffeshop.app.product.cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.coffeshop.app.user.UserDTO;

@WebServlet("/cart/*")
public class CartController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CartService service = new CartService();

	public CartController() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String url = request.getRequestURI();
		url = url.substring(url.lastIndexOf("/"));

		HttpSession session = request.getSession();
		UserDTO userDTO = (UserDTO)session.getAttribute("user");
	    
	    if(userDTO == null) {
	        response.getWriter().write("fail: login_required");
	        return;
	    }
		
	    String userId = userDTO.getUser_id();
	    
		switch (url) {
		case "/addCart":
			response.setContentType("text/plain; charset=UTF-8");
			int prodId = Integer.parseInt(request.getParameter("prodId"));
			String option = request.getParameter("option");
			
			int result = service.addCart(userId, prodId, option);
			if(result > 0) {
				response.getWriter().write("success");
			} else {
				response.getWriter().write("fail");
			}	
			break;
		case "/list": 
			response.setContentType("text/plain; charset=UTF-8");
            try {
                List<CartDTO> cartList = service.getCartList(userId);
                
                int totalPrice = 0;
                for (CartDTO cart : cartList) {
                    totalPrice += (cart.getPrice() * cart.getQuantity());
                }

                request.setAttribute("cartList", cartList);
                request.setAttribute("totalPrice", totalPrice);
                
                request.getRequestDispatcher("/WEB-INF/views/cart/cartList.jsp").forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
            }
            break;
		case "/update":
		    try {
		        String cartIdStr = request.getParameter("cartId");
		        if (cartIdStr == null || cartIdStr.isBlank()) {
		            response.getWriter().write("fail: no cartId");
		            break;
		        }
		        int cartId = Integer.parseInt(cartIdStr);

		        String deltaParam = request.getParameter("deleteOrAdd"); 
		        String qtyParam = request.getParameter("quantity");    
		        
		        int finalQuantity = 0;

		        if (deltaParam != null) {
		            int currentQty = service.getCartItemQuantity(cartId);
		            finalQuantity = currentQty + Integer.parseInt(deltaParam);
		        } else if (qtyParam != null) {
		        	finalQuantity = Integer.parseInt(qtyParam);
		        } else {
		            response.getWriter().write("fail: no quantity data");
		            break;
		        }

		        if (finalQuantity <= 0) {
		            int deleteResult = service.deleteCartItem(cartId);
		            if (deleteResult > 0) response.getWriter().write("success");
		            else response.getWriter().write("fail");
		        } else {
		            int updateResult = service.updateCartQuantity(cartId, finalQuantity);
		            if (updateResult > 0) response.getWriter().write("success");
		            else response.getWriter().write("fail");
		        }
		        break;
		    } catch (Exception e) {
		        e.printStackTrace();
		        response.getWriter().write("fail: servlet Exception");
		    }
		    break;   
            
		}
	}
}
