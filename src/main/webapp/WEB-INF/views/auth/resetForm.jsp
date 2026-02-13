<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>비밀번호 재설정 - CoffeeShop</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-stone-50 flex items-center justify-center min-h-screen">
    <div class="max-w-md w-full bg-white p-8 rounded-2xl shadow-xl border border-stone-100">
        <h2 class="text-2xl font-bold text-stone-800 mb-6 text-center">새 비밀번호 설정</h2>

        <form id="resetForm" action="${pageContext.request.contextPath}/auth/reset-password" method="POST" class="space-y-6">
            <input type="hidden" name="token" value="${token}">
            <input type="hidden" name="userId" value="${userId}">

            <div>
                <label class="block text-sm font-semibold text-stone-700 mb-2">새 비밀번호</label>
                <input type="password" id="newPassword" name="newPassword" placeholder="8자 이상 입력" required
                       class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-500/20 focus:border-amber-500 outline-none">
            </div>
            <div>
                <label class="block text-sm font-semibold text-stone-700 mb-2">비밀번호 확인</label>
                <input type="password" id="confirmPassword" placeholder="다시 한 번 입력" required
                       class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-500/20 focus:border-amber-500 outline-none">
                <p id="msg" class="text-xs mt-2"></p>
            </div>
            
            <button type="submit" id="submitBtn" disabled
                    class="w-full py-4 bg-stone-300 text-white font-bold rounded-xl shadow-lg transition-all cursor-not-allowed">
                비밀번호 변경하기
            </button>
        </form>
    </div>

    <script>
        const pw = document.getElementById('newPassword');
        const confirm = document.getElementById('confirmPassword');
        const msg = document.getElementById('msg');
        const btn = document.getElementById('submitBtn');

        function validate() {
            if (pw.value && confirm.value) {
                if (pw.value === confirm.value) {
                    msg.innerText = "비밀번호가 일치합니다.";
                    msg.className = "text-xs mt-2 text-green-600";
                    btn.disabled = false;
                    btn.className = "w-full py-4 bg-amber-900 text-white font-bold rounded-xl shadow-lg hover:bg-amber-800 transition-all";
                } else {
                    msg.innerText = "비밀번호가 일치하지 않습니다.";
                    msg.className = "text-xs mt-2 text-red-500";
                    btn.disabled = true;
                    btn.className = "w-full py-4 bg-stone-300 text-white font-bold rounded-xl shadow-lg cursor-not-allowed";
                }
            }
        }

        pw.addEventListener('input', validate);
        confirm.addEventListener('input', validate);
    </script>
</body>
</html>