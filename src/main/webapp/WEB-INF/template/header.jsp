<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<header class="sticky top-0 z-40 w-full bg-white/80 backdrop-blur-md border-b border-stone-200">
    <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex justify-between items-center h-16">
            <div class="flex items-center gap-2 cursor-pointer" onclick="location.href='${pageContext.request.contextPath}/main'">
                <div class="w-8 h-8 bg-amber-800 rounded-full flex items-center justify-center">
                    <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5 text-white" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 20px; color: white;">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z" />
                    </svg>
                </div>
                <h1 class="text-xl font-serif font-bold tracking-tight text-amber-900">Brew & Bean</h1>
            </div>

            <div class="flex items-center gap-4">
                <button onclick="toggleAIModal(true)" class="hidden md:flex items-center gap-2 px-4 py-2 text-sm font-medium text-amber-900 hover:text-amber-700 transition-colors">
                    AI 추천
                </button>

                <button onclick="toggleCart(true)" class="relative p-2 text-stone-600 hover:text-amber-900 transition-colors">
                    <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 24px;">
                        <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 11V7a4 4 0 00-8 0v4M5 9h14l1 12H4L5 9z" />
                    </svg>
                    <span id="cart-badge" class="absolute -top-1 -right-1 bg-amber-600 text-white text-[10px] font-bold w-5 h-5 flex items-center justify-center rounded-full hidden">0</span>
                </button>

                <div class="flex items-center gap-2 ml-2 border-l pl-4 border-stone-200">
                    <c:choose>
                        <c:when test="${not empty sessionScope.user}">
                            <span class="text-sm font-medium text-stone-600">
                                <span class="text-amber-900 font-bold">${sessionScope.user.name}</span>님
                            </span>
                            <button onclick="location.href='${pageContext.request.contextPath}/logout'" 
                                    class="text-xs px-3 py-1.5 border border-stone-300 rounded-full hover:bg-stone-100 transition-colors">
                                로그아웃
                            </button>
                        </c:when>
                        
                        <c:otherwise>
                            <button onclick="location.href='${pageContext.request.contextPath}/login'" 
                                    class="px-4 py-2 text-sm font-bold bg-stone-900 text-white rounded-full hover:bg-stone-800 transition-all shadow-md">
                                로그인
                            </button>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</header>