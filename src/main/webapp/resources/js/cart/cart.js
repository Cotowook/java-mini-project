function getCartList() {
    fetch(contextPath + "/cart/list", {
        method: "POST"
    })
    .then(res => res.text())
    .then(result => {
        if (result.includes("login_required")) {
            alert("로그인 후 이용 가능합니다.");
            location.href = contextPath + "/login"; 
            return; 
        }

        const container = document.getElementById('cart-container');
        if (!container) return;

        container.innerHTML = result;
        container.classList.remove('translate-y-full');
				
        updateBadgeFromDOM();
    })
    .catch(e => console.error("장바구니 로딩 에러:", e));
}

function addCart(prodId, option) {
    const params = new URLSearchParams();
    params.append("prodId", prodId);
    params.append("option", option);

    fetch(contextPath + "/cart/addCart", {
        method: 'POST',
        headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
        body: params
    })
    .then(res => res.text())
    .then(result => {
        if (result.includes("login_required")) {
            alert("로그인 후 이용 가능합니다.");
            location.href = contextPath + "/login";
            return;
        }

        if (result.trim() === "success") {
            getCartList(); 
            
        } else {
            alert("장바구니 담기에 실패했습니다.");
        }
    })
    .catch(e => console.error("addCart 에러:", e));
}

function updateBadgeOnly() {
    fetch(contextPath + "/cart/list", { method: 'POST' })
    .then(res => res.text())
    .then(result => {
        if (result.includes("login_required")) return;

        const tempDiv = document.createElement('div');
        tempDiv.innerHTML = result;
        
        const countData = tempDiv.querySelector('#cart-count-data');
        const badge = document.getElementById('cart-badge');

        if (countData && badge) {
            const count = parseInt(countData.value);
            badge.innerText = count;
            count > 0 ? badge.classList.remove('hidden') : badge.classList.add('hidden');
        }
    });
}

function changeQty(cartId, deleteOrAdd) {
    const params = new URLSearchParams();
    params.append("cartId", cartId);
    params.append("deleteOrAdd", deleteOrAdd);

    fetch(contextPath + "/cart/update", {
        method: "POST",
        body: params,
        headers: { "Content-Type": "application/x-www-form-urlencoded" }
    })
    .then(res => res.text())
    .then(result => {
        if (result.trim() === "success") {
            getCartList(); 
        }
    }).catch(e => alert("업데이트 실패"));
}

function updateQty(cartId, quantity) {
    if (quantity < 1 || quantity === "") return;

    const params = new URLSearchParams();
    params.append("cartId", cartId);
    params.append("quantity", quantity);

    fetch(contextPath + "/cart/update", {
        method: "POST",
        body: params,
        headers: { "Content-Type": "application/x-www-form-urlencoded" }
    })
    .then(() => getCartList())
    .catch(e => alert("업데이트 실패"));
}

function updateBadgeFromDOM() {
    const countData = document.getElementById('cart-count-data');
    const badge = document.getElementById('cart-badge');
    if (countData && badge) {
        const count = parseInt(countData.value);
        badge.innerText = count;
        count > 0 ? badge.classList.remove('hidden') : badge.classList.add('hidden');
    }
}

function closeCart() {
    document.getElementById('cart-container').classList.add('translate-y-full');
}

document.addEventListener("DOMContentLoaded", function() {
    updateBadgeOnly();
});