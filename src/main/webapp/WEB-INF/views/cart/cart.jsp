<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<div id="cart-drawer"
	class="fixed inset-0 z-50 flex justify-end overflow-hidden hidden">
	<div
		class="absolute inset-0 bg-stone-900/40 backdrop-blur-sm transition-opacity"
		onclick="toggleCart(false)"></div>

	<div
		class="relative w-full max-w-md bg-white shadow-2xl flex flex-col animate-slide-in h-full">
		<div
			class="p-6 border-b border-stone-100 flex items-center justify-between bg-stone-50">
			<h2 class="text-xl font-bold text-stone-900 font-serif">Order
				Details</h2>
			<button onclick="toggleCart(false)"
				class="p-2 hover:bg-white rounded-full transition-colors">
				<svg xmlns="http://www.w3.org/2000/svg"
					class="h-6 w-6 text-stone-400" fill="none" viewBox="0 0 24 24"
					stroke="currentColor" style="width: 24px;">
                    <path stroke-linecap="round" stroke-linejoin="round"
						stroke-width="2" d="M6 18L18 6M6 6l12 12" />
                </svg>
			</button>
		</div>

		<div id="cart-items" class="flex-1 overflow-y-auto p-6 space-y-6">
			<!-- JS will populate this -->
		</div>

		<div class="p-6 border-t border-stone-100 bg-stone-50">
			<div class="flex justify-between items-center mb-6">
				<span class="text-stone-500">Order Total</span> <span
					id="cart-total"
					class="text-2xl font-bold text-stone-900 font-serif">₩0</span>
			</div>

			<button id="order-btn" disabled
				class="w-full py-4 bg-amber-800 text-white font-bold rounded-2xl shadow-lg hover:bg-amber-900 transition-all disabled:opacity-50 disabled:bg-stone-300 transform active:scale-[0.98]">
				ORDER NOW</button>
		</div>
	</div>
</div>
