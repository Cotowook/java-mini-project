<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<div class="py-8">
    <div id="menu-container" class="grid grid-cols-10 sm:grid-cols-3 lg:grid-cols-3 xl:grid-cols-3 gap-6">
        <c:forEach var="item" items="${menu}">
            <div class="menu-item group bg-white rounded-2xl overflow-hidden border border-stone-200 hover:shadow-xl transition-all duration-300 flex flex-col" 
                 data-category="${item.category}">
                
                <div class="relative h-48 overflow-hidden bg-stone-100">
                   <img src="${item.image_path}" alt="${item.name}" 
                         class="w-full h-full object-cover group-hover:scale-110 transition-transform duration-500"> --%>
                    
                    <div class="absolute top-3 right-3 flex gap-1">
                        <c:if test="${item.isHot == 'Y'}">
                            <span class="px-2 py-1 bg-red-50 text-red-600 text-[10px] font-bold rounded uppercase">Hot</span>
                        </c:if>
                        <c:if test="${item.isIced == 'Y'}">
                            <span class="px-2 py-1 bg-blue-50 text-blue-600 text-[10px] font-bold rounded uppercase">Iced</span>
                        </c:if>
                        <c:if test="${item.isIced == 'N' && item.isHot == 'N'}">
                        </c:if>
                    </div>
                </div>
                
                <div class="p-5 flex-1 flex flex-col">
                    <h3 class="font-semibold text-lg text-stone-900 mb-1">${item.name}</h3>
                    <p class="text-sm text-stone-500 mb-4 flex-1 line-clamp-2">${item.description}</p>
                    
                    <div class="flex items-center justify-between mt-auto">
                        <span class="text-lg font-bold text-amber-900">
                            ₩<fmt:formatNumber value="${item.price}" pattern="#,###" />
                        </span>
                        
                        <div class="flex gap-1">
                            <c:choose>
                                <c:when test="${item.isHot == 'Y' || item.isIced == 'Y'}">
                                    <c:if test="${item.isHot == 'Y'}">
                                        <button onclick="addToCart('${item.prod_id}', 'hot')" class="p-2 bg-stone-100 hover:bg-red-100 text-stone-600 hover:text-red-700 rounded-lg transition-colors" title="Hot 주문">
                                            <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" viewBox="0 0 20 20" fill="currentColor">
                                                <path fill-rule="evenodd" d="M12.395 2.553a1 1 0 00-1.4503-.385c-.345.23-.614.558-.822.86-.319.462-.54.928-.753 1.468-.215.545-.453 1.141-.964 1.789-.401.51-.902 1.002-1.371 1.411L3 11a1 1 0 001.447 1.894l.847-.423c1.018-.51 1.637-1.144 2.175-1.854a6.022 6.022 0 00.623-2.743c.007-.151.048-.285.117-.411a.5.5 0 01.905.103 2.14 2.14 0 00.413 1.012c.4.53 1.145 1.074 1.997 1.313a.5.5 0 01.32.736 2.05 2.05 0 00-.21 1.042c0 .546.101 1.1.33 1.632.228.531.554 1.066.822 1.547.269.48.513.882.613 1.143a1.001 1.001 0 001.88-.727c-.067-.174-.297-.565-.544-.997-.247-.432-.55-.917-.756-1.405a4.013 4.013 0 01-.26-1.474c0-.756.126-1.457.368-2.054a10.983 10.983 0 011.058-2.12c.247-.386.533-.767.756-1.127.222-.36.4-.69.492-.93a1 1 0 00-1.201-1.202c-.183.056-.413.167-.655.334-.236.162-.486.377-.733.626a.5.5 0 01-.84-.247 1.8 1.8 0 00-.095-.316c-.053-.146-.101-.283-.13-.393a1.5 1.5 0 00-.181-.462z" clip-rule="evenodd" />
                                            </svg>
                                        </button>
                                    </c:if>
                                    <c:if test="${item.isIced == 'Y'}">
                                        <button onclick="addToCart('${item.prod_id}', 'iced')" class="p-2 bg-stone-100 hover:bg-blue-100 text-stone-600 hover:text-blue-700 rounded-lg transition-colors" title="Ice 주문">
                                            <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" viewBox="0 0 20 20" fill="currentColor">
                                                <path fill-rule="evenodd" d="M10 2a1 1 0 011 1v1.323l.395-.228a1 1 0 011 1.732L12 6l.395.228a1 1 0 01-1 1.732l-.395-.228V9a1 1 0 11-2 0V7.732l-.395.228a1 1 0 01-1-1.732L9 6l-.395-.228a1 1 0 011-1.732l.395.228V3a1 1 0 011-1zm6.03 4.97a1 1 0 011.415 0l.935.935a1 1 0 01-1.414 1.414l-.935-.935a1 1 0 010-1.414zM4.97 6.03a1 1 0 010 1.415l-.935.935a1 1 0 11-1.414-1.414l.935-.935a1 1 0 011.414 0zm9.06 9.06a1 1 0 010 1.414l-.935.935a1 1 0 11-1.414-1.414l.935-.935a1 1 0 011.414 0zm-9.06 0a1 1 0 011.414 0l.935.935a1 1 0 01-1.414 1.414l-.935-.935a1 1 0 010-1.414zM10 11a1 1 0 011 1v1.323l.395-.228a1 1 0 011 1.732L12 15l.395.228a1 1 0 01-1 1.732l-.395-.228V18a1 1 0 11-2 0v-1.323l-.395.228a1 1 0 01-1-1.732L9 15l-.395-.228a1 1 0 011-1.732l.395.228V12a1 1 0 011-1z" clip-rule="evenodd" />
                                            </svg>
                                        </button>
                                    </c:if>
                                </c:when>
                                <c:otherwise>
                                    <button onclick="addToCart('${item.prod_id}', 'none')" class="px-4 py-2 bg-amber-800 hover:bg-amber-900 text-white text-xs font-bold rounded-lg transition-colors shadow-sm">
                                        ADD
                                    </button>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<script>
    // 카테고리 필터링 (JS)
    function filterCategory(category) {
        const items = document.querySelectorAll('.menu-item');
        const buttons = document.querySelectorAll('.category-btn');

        // 버튼 스타일 토글
        buttons.forEach(btn => {
            btn.classList.remove('bg-amber-800', 'text-white', 'shadow-lg');
            btn.classList.add('bg-white', 'text-stone-600', 'border-stone-200');
        });
        
        const activeBtn = document.getElementById('btn-' + category);
        if(activeBtn) {
            activeBtn.classList.add('bg-amber-800', 'text-white', 'shadow-lg');
            activeBtn.classList.remove('bg-white', 'text-stone-600', 'border-stone-200');
        }

        // 아이템 노출/숨김
        items.forEach(item => {
            if (category === 'All' || item.getAttribute('data-category') === category) {
                item.style.display = 'flex';
            } else {
                item.style.display = 'none';
            }
        });
    }

    // 장바구니 로직 (추후 서블릿 연동)
    function addToCart(prodId, option) {
        console.log("Cart Add Request - Product ID:", prodId, "Option:", option);
        alert("상품을 장바구니에 담았습니다.");
        // TODO: location.href 또는 Ajax를 이용해 CartServlet.do 호출
    }
</script>