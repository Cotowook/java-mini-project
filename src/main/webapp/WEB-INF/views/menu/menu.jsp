<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<section class="pb-24">
    <div class="flex items-center justify-between mb-8">
        <h3 class="text-2xl font-serif font-bold text-stone-900">Explore Our Menu</h3>
        <div class="h-px bg-stone-200 flex-1 mx-8 hidden sm:block"></div>
    </div>

   
    <c:import url="/WEB-INF/views/menu/menuGrid.jsp"/>
</section>
