<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<input type="hidden" id="cart-count-data" value="${cartList.size()}">
<div class="bg-white rounded-t-3xl shadow-[0_-10px_25px_-5px_rgba(0,0,0,0.1)] border-t border-stone-200 flex flex-col" 
     style="height: 35vh;"> <div class="px-6 py-3 border-b border-stone-100 flex justify-between items-center bg-stone-50 rounded-t-3xl">
        <h2 class="text-lg font-bold text-stone-900">내 장바구니 <span class="text-amber-800 text-sm ml-1">${cartList.size()}개</span></h2>
        <button onclick="closeCart()" class="text-stone-400 hover:text-stone-600 p-1">
            <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M19 9l-7 7-7-7" />
            </svg>
        </button>
    </div>
    
    <div class="flex-1 overflow-y-auto px-6 py-2 no-scrollbar">
        <c:choose>
            <c:when test="${empty cartList}">
                <div class="h-full flex flex-col items-center justify-center text-stone-400">
                    <p>장바구니가 비어있습니다.</p>
                </div>
            </c:when>
            <c:otherwise>
                <c:forEach var="cart" items="${cartList}">
                    <div class="flex items-center justify-between py-3 border-b border-stone-50 last:border-0">
                        <div class="flex items-center gap-3">
                            <img src="${cart.image_path}" class="w-10 h-10 rounded-lg object-cover">
                            <div>
                                <p class="font-semibold text-stone-800 text-sm">${cart.name}</p>
                                <p class="text-[10px] text-stone-400 uppercase">${cart.ice_hot}</p>
                            </div>
                        </div>
                        
                        <div class="flex items-center gap-4">
                            <div class="flex items-center bg-stone-100 rounded-full px-2 py-1">
                                <button onclick="changeQty('${cart.cart_id}', -1)" class="w-6 h-6 flex items-center justify-center text-stone-500 hover:text-amber-900">-</button>
															 <input type="number" value="${cart.quantity}" onchange="updateQty('${cart.cart_id}', this.value)" class="w-8 text-center bg-transparent text-xs font-bold focus:outline-none [appearance:textfield] [&::-webkit-outer-spin-button]:appearance-none [&::-webkit-inner-spin-button]:appearance-none">
                                <button onclick="changeQty('${cart.cart_id}', 1)" class="w-6 h-6 flex items-center justify-center text-stone-500 hover:text-amber-900">+</button>
                            </div>
                            <p class="font-bold text-stone-900 text-sm w-16 text-right">
                                ₩<fmt:formatNumber value="${cart.price * cart.quantity}" pattern="#,###" />
                            </p>
                        </div>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>
    
    <div class="px-6 py-4 bg-white border-t border-stone-100 flex items-center justify-between">
        <div>
            <p class="text-[10px] text-stone-400 uppercase tracking-wider">Total Price</p>
            <p class="text-xl font-black text-amber-900">₩<fmt:formatNumber value="${totalPrice}" pattern="#,###" /></p>
        </div>
        <button onclick="orderNow()" class="px-8 py-3 bg-amber-800 hover:bg-amber-900 text-white font-bold rounded-xl transition-all shadow-md">
            주문하기
        </button>
    </div>
</div>