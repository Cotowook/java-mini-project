<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Digital cafe</title>

<script src="https://cdn.tailwindcss.com"></script>
<script>const contextPath = "${pageContext.request.contextPath}"</script>
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;700&family=Playfair+Display:wght@700&display=swap" rel="stylesheet">
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body>
	<c:import url="/WEB-INF/template/header.jsp" />

	<main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 w-full">
		<!-- Hero Section -->
		<section class="py-12 md:py-20 text-center space-y-6">
			<span
				class="inline-block px-4 py-1 bg-amber-100 text-amber-900 rounded-full text-xs font-bold uppercase tracking-wider">
				Premium Handcrafted Coffee </span>
			<h2
				class="text-4xl md:text-6xl font-serif font-bold text-stone-900 leading-tight">
				당신의 일상에<br /> <span class="text-amber-800">품격있는 휴식</span>을 선물하세요
			</h2>
			<p class="text-stone-500 max-w-xl mx-auto text-lg">
				<c:choose>
					<c:when test="${not empty sessionScope.user}">
						<strong>${sessionScope.user.name}님</strong>, 다시 만나서 반가워요!<br />
            오늘의 완벽한 한 잔을 준비해 두었습니다.
        </c:when>
					<c:otherwise>
            Brew & Bean은 엄선된 원두와 장인의 손길로<br />
            가장 완벽한 한 잔의 경험을 약속합니다.
        </c:otherwise>
				</c:choose>
			</p>

			<button onclick="toggleAIModal(true)"
				class="mt-4 px-8 py-4 bg-stone-900 text-white rounded-full font-bold shadow-xl hover:shadow-2xl hover:bg-stone-800 transition-all transform active:scale-95 flex items-center gap-3 mx-auto">
				<span>AI 바리스타에게 추천 받기</span>
				<div class="w-2 h-2 bg-amber-400 rounded-full animate-pulse"></div>
			</button>
		</section>
		
		<%@ include file="/WEB-INF/views/menu/menu.jsp"%>
		
		<div id="cart-container" class="fixed bottom-0 left-0 right-0 z-50 transform translate-y-full transition-transform duration-300">
    </div>
	</main>

	<c:import url="/WEB-INF/template/footer.jsp" />
	<script src="./resources/js/menu/menu.js"></script>
	<script src="./resources/js/cart/cart.js"></script>
</body>
</html>