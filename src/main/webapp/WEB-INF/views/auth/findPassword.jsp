<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>비밀번호 찾기 - CoffeeShop</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-stone-50 flex items-center justify-center min-h-screen">
    <div class="max-w-md w-full bg-white p-8 rounded-2xl shadow-xl border border-stone-100">
        <h2 class="text-2xl font-bold text-stone-800 mb-2 text-center">비밀번호 찾기</h2>
        <p class="text-stone-500 text-sm text-center mb-8">가입하신 아이디와 이메일을 입력하시면<br>재설정 링크를 보내드립니다.</p>

        <form action="${pageContext.request.contextPath}/auth/find-password" method="POST" class="space-y-6">
            <div>
                <label class="block text-sm font-semibold text-stone-700 mb-2">아이디</label>
                <input type="text" name="userId" placeholder="아이디를 입력하세요" required
                       class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-500/20 focus:border-amber-500 outline-none">
            </div>
            <div>
                <label class="block text-sm font-semibold text-stone-700 mb-2">네이버 이메일</label>
                <input type="email" name="email" placeholder="example@naver.com" required
                       class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-500/20 focus:border-amber-500 outline-none">
            </div>
            <button type="submit" class="w-full py-4 bg-amber-900 text-white font-bold rounded-xl shadow-lg hover:bg-amber-800 transition-all">
                재설정 메일 보내기
            </button>
        </form>
        
        <div class="mt-6 text-center">
            <a href="login" class="text-sm text-stone-400 hover:text-amber-700 underline">로그인으로 돌아가기</a>
        </div>
    </div>
</body>
</html>