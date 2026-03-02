<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Checkout</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .qty-btn {
            width: 35px;
            height: 35px;
            font-weight: bold;
        }
    </style>
</head>

<body class="bg-light">
<div class="container py-5">
    <h2 class="text-center mb-5 fw-bold">Checkout</h2>

    <form action="${pageContext.request.contextPath}/confirmOrder" method="post">
        <div class="row">
            <div class="col-lg-8">
                <div class="card shadow-sm border-0 rounded-4 p-4 mb-4">
                    <c:if test="${checkoutType == 'single'}">
                        <div class="row align-items-center mb-4 product-row">
                            <div class="col-md-3 text-center">
                                <img src="${product.imageUrl}" class="img-fluid" style="max-height:120px;">
                            </div>
                            <div class="col-md-4">
                                <h5 class="fw-bold">${product.productName}</h5>
                                <p class="text-success fw-semibold">
                                    Rs <span class="price">${product.price}</span>
                                </p>
                            </div>
                            <div class="col-md-3 text-center">
                                <div class="d-flex justify-content-center align-items-center">
                                    <button type="button" class="btn btn-outline-secondary qty-btn" onclick="decreaseQty(this)">-</button>
                                    <input type="text" name="quantities" value="1" class="form-control text-center mx-2 qty-input" style="width:60px;" readonly>
                                    <input type="hidden" name="productIds" value="${product.productId}">
                                    <button type="button" class="btn btn-outline-secondary qty-btn" onclick="increaseQty(this)">+</button>
                                </div>
                            </div>
                            <div class="col-md-2 text-end">
                                <span class="fw-bold item-total">Rs 0.00</span>
                            </div>
                        </div>
                    </c:if>

                    <c:if test="${checkoutType == 'cart'}">
                        <c:forEach var="item" items="${cartItems}">
                            <div class="row align-items-center mb-4 product-row">
                                <div class="col-md-3 text-center">
                                    <img src="${item.product.imageUrl}" class="img-fluid" style="max-height:120px;">
                                </div>
                                <div class="col-md-4">
                                    <h5 class="fw-bold">${item.product.productName}</h5>
                                    <p class="text-success fw-semibold">
                                        Rs <span class="price">${item.product.price}</span>
                                    </p>
                                </div>
                                <div class="col-md-3 text-center">
                                    <div class="d-flex justify-content-center align-items-center">
                                        <button type="button" class="btn btn-outline-secondary qty-btn" onclick="decreaseQty(this)">-</button>
                                        <input type="text" name="quantities" value="${item.quantity}" class="form-control text-center mx-2 qty-input" style="width:60px;" readonly>
                                        <input type="hidden" name="productIds" value="${item.product.productId}">
                                        <button type="button" class="btn btn-outline-secondary qty-btn" onclick="increaseQty(this)">+</button>
                                    </div>
                                </div>
                                <div class="col-md-2 text-end">
                                    <span class="fw-bold item-total">Rs 0.00</span>
                                </div>
                            </div>
                            <hr>
                        </c:forEach>
                    </c:if>
                </div>
            </div>

            <div class="col-lg-4">
                <div class="card shadow border-0 rounded-4 p-4">
                    <h4 class="fw-bold mb-4">Order Summary</h4>

                    <h5>
                        Total:
                        <span class="text-success fw-bold" id="grandTotal">Rs 0.00</span>
                    </h5>

                    <hr>

                    <div class="mb-3">
                        <label class="form-label fw-semibold">Delivery Address</label>
                        <textarea name="address" class="form-control" rows="3" required>${savedAddress}</textarea>
                    </div>

                    <div class="mb-4">
                        <label class="form-label fw-semibold">Payment Method</label>
                        <select name="paymentMethod" class="form-select" required>
                            <option value="">Select Payment</option>
                            <option value="COD">Cash on Delivery</option>
                            <option value="CARD">Credit / Debit Card</option>
                            <option value="UPI">UPI</option>
                        </select>
                    </div>

                    <button type="submit" class="btn btn-success w-100 py-2 fw-semibold rounded-3">
                        Confirm Order
                    </button>
                </div>
            </div>
        </div>
    </form>
</div>

<script>
    function increaseQty(button) {
        const row = button.closest(".product-row");
        const input = row.querySelector(".qty-input");
        input.value = parseInt(input.value, 10) + 1;
        calculateTotals();
    }

    function decreaseQty(button) {
        const row = button.closest(".product-row");
        const input = row.querySelector(".qty-input");
        if (parseInt(input.value, 10) > 1) {
            input.value = parseInt(input.value, 10) - 1;
        }
        calculateTotals();
    }

    function calculateTotals() {
        const rows = document.querySelectorAll(".product-row");
        let grandTotal = 0;

        rows.forEach((row) => {
            const price = parseFloat(row.querySelector(".price").innerText);
            const qty = parseInt(row.querySelector(".qty-input").value, 10);
            const itemTotal = price * qty;

            row.querySelector(".item-total").innerText = "Rs " + itemTotal.toFixed(2);
            grandTotal += itemTotal;
        });

        document.getElementById("grandTotal").innerText = "Rs " + grandTotal.toFixed(2);
    }

    window.onload = calculateTotals;
</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
