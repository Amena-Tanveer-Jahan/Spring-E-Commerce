<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>My Orders</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold m-0">My Orders</h2>
        <div class="d-flex gap-2">
            <a href="${pageContext.request.contextPath}/home" class="btn btn-outline-secondary">Home</a>
            <a href="${pageContext.request.contextPath}/cart" class="btn btn-outline-primary">Cart</a>
        </div>
    </div>

    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty orders}">
            <div class="alert alert-info">No orders placed yet.</div>
        </c:when>
        <c:otherwise>
            <c:forEach var="order" items="${orders}">
                <div class="card shadow-sm border-0 mb-4">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-start flex-wrap gap-3 mb-3">
                            <div>
                                <h5 class="mb-1">Order #${order.orderId}</h5>
                                <div class="text-muted">Placed on: ${order.orderDate}</div>
                            </div>
                            <div class="text-end">
                                <div><strong>Payment:</strong> ${order.paymentMethod}</div>
                                <div><strong>Total:</strong> Rs <fmt:formatNumber value="${order.totalAmount}" type="number" minFractionDigits="2"/></div>
                            </div>
                        </div>

                        <div class="mb-3">
                            <strong>Address:</strong> ${order.address}
                        </div>

                        <div class="table-responsive">
                            <table class="table table-sm align-middle mb-0">
                                <thead>
                                <tr>
                                    <th>Product</th>
                                    <th class="text-center">Qty</th>
                                    <th class="text-end">Price</th>
                                    <th class="text-end">Subtotal</th>
                                </tr>
                                </thead>
                                <tbody>
                                <c:forEach var="item" items="${order.items}">
                                    <tr>
                                        <td>${item.product.productName}</td>
                                        <td class="text-center">${item.quantity}</td>
                                        <td class="text-end">Rs <fmt:formatNumber value="${item.price}" type="number" minFractionDigits="2"/></td>
                                        <td class="text-end">Rs <fmt:formatNumber value="${item.price * item.quantity}" type="number" minFractionDigits="2"/></td>
                                    </tr>
                                </c:forEach>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </c:otherwise>
    </c:choose>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
