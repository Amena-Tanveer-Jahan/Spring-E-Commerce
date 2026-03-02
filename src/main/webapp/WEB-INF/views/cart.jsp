<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>Your Cart</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">
<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold m-0">Your Cart</h2>
        <div class="d-flex gap-2">
            <a href="${pageContext.request.contextPath}/home" class="btn btn-outline-dark">Home</a>
            <a href="${pageContext.request.contextPath}/my-orders" class="btn btn-outline-secondary">My Orders</a>
        </div>
    </div>

    <c:choose>
        <c:when test="${not empty cartItems}">
            <div class="row g-4">
                <c:forEach var="item" items="${cartItems}">
                    <div class="col-lg-4 col-md-6">
                        <div class="card shadow-sm border-0 rounded-4 text-center h-100">
                            <div class="p-3" style="height:220px; display:flex; align-items:center; justify-content:center;">
                                <img src="${item.product.imageUrl}" class="img-fluid" style="max-height:180px;">
                            </div>

                            <div class="card-body">
                                <h5 class="fw-bold">${item.product.productName}</h5>

                                <p class="text-success fw-semibold mb-2">
                                    Rs <fmt:formatNumber value="${item.product.price}" type="number" minFractionDigits="2"/>
                                </p>

                                <div class="d-flex justify-content-center align-items-center mb-3">
                                    <form action="${pageContext.request.contextPath}/updateQuantity" method="post">
                                        <input type="hidden" name="item" value="${item.cartItemId}">
                                        <input type="hidden" name="action" value="decrease">
                                        <button class="btn btn-outline-secondary btn-sm">-</button>
                                    </form>

                                    <span class="mx-3 fw-bold fs-5">${item.quantity}</span>

                                    <form action="${pageContext.request.contextPath}/updateQuantity" method="post">
                                        <input type="hidden" name="item" value="${item.cartItemId}">
                                        <input type="hidden" name="action" value="increase">
                                        <button class="btn btn-outline-secondary btn-sm">+</button>
                                    </form>
                                </div>

                                <h6 class="text-dark fw-bold">
                                    Item Total:
                                    <span class="text-success">
                                        Rs <fmt:formatNumber value="${item.product.price * item.quantity}" type="number" minFractionDigits="2"/>
                                    </span>
                                </h6>

                                <a href="${pageContext.request.contextPath}/removeFromCart?productId=${item.product.productId}" class="btn btn-sm btn-danger rounded-pill mt-3 px-4">
                                    Remove
                                </a>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <div class="card shadow mt-5 border-0 rounded-4 p-4 text-center">
                <h4 class="fw-bold">
                    Total Price:
                    <span class="text-success">
                        Rs <fmt:formatNumber value="${totalPrice}" type="number" minFractionDigits="2"/>
                    </span>
                </h4>

                <form action="${pageContext.request.contextPath}/checkoutCart" method="post" class="mt-3">
                    <button type="submit" class="btn btn-success px-5 py-2 rounded-3 fw-semibold">
                        Place Order
                    </button>
                </form>
                <a href="${pageContext.request.contextPath}/home" class="btn btn-outline-dark px-4 py-2 rounded-3">Continue Shopping</a>
            </div>
        </c:when>

        <c:otherwise>
            <div class="alert alert-info text-center">Your cart is empty.</div>
        </c:otherwise>
    </c:choose>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
