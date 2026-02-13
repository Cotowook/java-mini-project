<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>로그인 | Brew & Bean</title>
<script src="https://cdn.tailwindcss.com"></script>
<link
	href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600&family=Playfair+Display:wght@700&display=swap"
	rel="stylesheet">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body class="bg-stone-50 flex flex-col min-h-screen">
	<c:import url="/WEB-INF/template/header.jsp" />

	<main class="flex-grow flex items-center justify-center px-4 py-12">
		<div
			class="max-w-md w-full bg-white rounded-3xl shadow-xl border border-stone-100 overflow-hidden">
			<div class="p-8 md:p-12">
				<div class="text-center mb-10">
					<h2 class="text-3xl font-serif font-bold text-stone-900 mb-2">Welcome
						Back</h2>
					<p class="text-stone-500">당신을 위한 완벽한 커피가 기다리고 있습니다.</p>
				</div>

				<form action="${pageContext.request.contextPath}/login"
					method="post" class="space-y-6">
					<div>
						<label for="id"
							class="block text-sm font-semibold text-stone-700 mb-2">아이디</label>
						<input type="text" name="id" id="id" required
							class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-800 focus:border-transparent outline-none transition-all"
							placeholder="아이디를 입력하세요">
					</div>

					<div>
						<div class="flex justify-between mb-2">
							<label for="password"
								class="block text-sm font-semibold text-stone-700">비밀번호</label>
							<a href="${pageContext.request.contextPath}/auth/find-password-view" class="text-xs text-amber-800 hover:underline">비밀번호를
								잊으셨나요?</a>
						</div>
						<input type="password" name="password" id="password" required
							class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-800 focus:border-transparent outline-none transition-all"
							placeholder="••••••••">
					</div>

					<c:if test="${not empty errMsg}">
						<div
							class="bg-red-50 text-red-600 text-sm p-3 rounded-lg text-center font-medium">
							${errMsg}</div>
					</c:if>

					<button type="submit"
						class="w-full py-4 bg-stone-900 text-white rounded-xl font-bold shadow-lg hover:bg-stone-800 transform active:scale-[0.98] transition-all">
						로그인하기</button>
				</form>

				<div class="mt-8 pt-6 border-t border-stone-100 text-center">
					<p class="text-stone-500 text-sm">
						아직 회원이 아니신가요? <a href="#"
							class="text-amber-900 font-bold hover:underline ml-1">회원가입</a>
					</p>
				</div>

				<div class="mt-6">
					<div class="relative flex items-center justify-center mb-6">
						<div class="border-t border-stone-200 w-full"></div>
						<span class="bg-white px-4 text-xs text-stone-400 absolute">또는</span>
					</div>
					<button onclick="location.href='${naverUrl}'"
						class="w-full py-3 bg-[#03C75A] text-white rounded-xl font-bold flex items-center justify-center gap-2 hover:opacity-90 transition-all">
						<span class="text-lg">N</span> 네이버로 시작하기
					</button>
				</div>
			</div>
		</div>
	</main>

	<c:import url="/WEB-INF/template/footer.jsp" />

</body>
</html>