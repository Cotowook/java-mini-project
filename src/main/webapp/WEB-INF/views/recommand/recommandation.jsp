<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<div id="ai-modal" class="fixed inset-0 z-50 flex items-center justify-center p-4 hidden">
    <div class="absolute inset-0 bg-stone-900/60 backdrop-blur-md" onclick="toggleAIModal(false)"></div>
    
    <div class="relative w-full max-w-lg bg-white rounded-3xl overflow-hidden shadow-2xl">
        <div class="p-8">
            <div class="flex items-center gap-3 mb-6">
                <div class="w-10 h-10 bg-amber-100 rounded-full flex items-center justify-center text-xl">✨</div>
                <div>
                    <h2 class="text-2xl font-bold font-serif text-stone-900">AI Barista</h2>
                    <p class="text-sm text-stone-500">당신의 취향을 분석해 최고의 메뉴를 골라드려요.</p>
                </div>
            </div>

            <div id="ai-form-container">
                <form id="ai-recommendation-form" class="space-y-6">
                    <div>
                        <label class="block text-sm font-semibold text-stone-700 mb-2">오늘 기분이 어떠신가요?</label>
                        <input id="input-mood" type="text" placeholder="예: 지치고 피곤해요, 상쾌해요" class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-500/20 focus:border-amber-500 outline-none" required>
                    </div>
                    <div>
                        <label class="block text-sm font-semibold text-stone-700 mb-2">평소 선호하는 맛은?</label>
                        <input id="input-preference" type="text" placeholder="예: 산미 있는 커피, 진한 우유" class="w-full px-4 py-3 rounded-xl border border-stone-200 focus:ring-2 focus:ring-amber-500/20 focus:border-amber-500 outline-none" required>
                    </div>
                    <button type="submit" class="w-full py-4 bg-amber-900 text-white font-bold rounded-xl shadow-lg hover:bg-amber-800 transition-all flex items-center justify-center gap-2">
                        추천 받기
                    </button>
                </form>
            </div>

            <div id="ai-result-container" class="hidden space-y-6">
                <!-- Result will be here -->
            </div>
        </div>
    </div>
</div>
