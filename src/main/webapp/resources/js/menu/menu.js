function addToCart(prodId, option) {
	const params = new URLSearchParams();
	params.append("prodId", prodId);
	params.append("option", option);
	
	fetch(contextPath + "/cart/addCart", {
		method: "POST",
		headers: { "Content-Type": "application/x-www-form-urlencoded" },
		body: params.toString()
	})
	.then(res => res.text())
	.then(result => {
	        if (result.trim() === "success") {
						getCartList();
	        } else {
	           alert("상품 담기에 실패했습니다: ");
	        }
	    })
	    .catch(e => alert("서버 통신 중 오류가 발생했습니다."));
}
