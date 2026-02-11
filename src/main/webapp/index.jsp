<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Digital cafe</title>

<script src="https://cdn.tailwindcss.com"></script>
	<style>
        body { font-family: 'Inter', sans-serif; }
        .font-serif { font-family: 'Playfair+Display', serif; }
        .no-scrollbar::-webkit-scrollbar { display: none; }
        @keyframes slideIn { from { transform: translateX(100%); } to { transform: translateX(0); } }
        .animate-slide-in { animation: slideIn 0.3s ease-out forwards; }
    </style>

</head>
<body>
	<c:import url="/WEB-INF/template/header.jsp"/>
	
	<main class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8 w-full">
        <!-- Hero Section -->
        <section class="py-12 md:py-20 text-center space-y-6">
            <span class="inline-block px-4 py-1 bg-amber-100 text-amber-900 rounded-full text-xs font-bold uppercase tracking-wider">
                Premium Handcrafted Coffee
            </span>
            <h2 class="text-4xl md:text-6xl font-serif font-bold text-stone-900 leading-tight">
                당신의 일상에<br />
                <span class="text-amber-800">품격있는 휴식</span>을 선물하세요
            </h2>
            <p class="text-stone-500 max-w-xl mx-auto text-lg">
                Brew & Bean은 엄선된 원두와 장인의 손길로<br />
                가장 완벽한 한 잔의 경험을 약속합니다.
            </p>
            
            <button onclick="toggleAIModal(true)" class="mt-4 px-8 py-4 bg-stone-900 text-white rounded-full font-bold shadow-xl hover:shadow-2xl hover:bg-stone-800 transition-all transform active:scale-95 flex items-center gap-3 mx-auto">
                <span>AI 바리스타에게 추천 받기</span>
                <div class="w-2 h-2 bg-amber-400 rounded-full animate-pulse"></div>
            </button>
        </section>
        
        <%@ include file="/WEB-INF/views/menu/menu.jsp" %>
    </main>
	
	<c:import url="/WEB-INF/template/footer.jsp"/>
</body>
</html>