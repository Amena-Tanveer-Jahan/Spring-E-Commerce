<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        @media (min-width: 992px) {
            .navbar .dropdown:hover .dropdown-menu {
                display: block;
                margin-top: 0;
            }
        }
    </style>
</head>

<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home?category=All">TechOuts</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto align-items-lg-center">
                <li class="nav-item text-white mt-2 me-3">Welcome, ${user.userName}</li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" id="categoryDropdownUser" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                        Categories
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="categoryDropdownUser">
                        <c:forEach var="cat" items="${categories}">
                            <li>
                                <a class="dropdown-item ${cat == currentCategory ? 'active' : ''}" href="${pageContext.request.contextPath}/home?category=${cat}">
                                    ${cat == 'All' ? 'All' : (cat == 'Laptop' ? 'Laptops' : cat)}
                                </a>
                            </li>
                        </c:forEach>
                    </ul>
                </li>

                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/cart">Cart</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/my-orders">My Orders</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/profile">Profile</a></li>
                <li class="nav-item"><a class="nav-link btn btn-primary text-white ms-2" href="${pageContext.request.contextPath}/logout">Logout</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="container py-4">
    <c:if test="${not empty message}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            ${message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
    </c:if>

    <h3 class="mb-4 text-center">Products</h3>

    <div class="row g-4">
        <c:forEach var="product" items="${products}">
            <div class="col-lg-4 col-md-6">
                <div class="card h-100 shadow-sm">
                    <div style="height:250px;display:flex;align-items:center;justify-content:center;background:#f8f9fa;padding:15px;">
                        <a href="${pageContext.request.contextPath}/product/${product.productId}">
                            <img src="${product.imageUrl}" alt="${product.productName}" style="max-height:200px; max-width:100%; object-fit:contain;">
                        </a>
                    </div>
                    <div class="card-body d-flex flex-column text-center">
                        <h5 class="card-title">
                            <a href="${pageContext.request.contextPath}/product/${product.productId}" class="text-decoration-none text-dark">
                                ${product.productName}
                            </a>
                        </h5>

                        <h6 class="text-success mb-3">Rs ${product.price}</h6>
                        <div class="d-flex gap-2 mt-auto">
                            <form action="${pageContext.request.contextPath}/cart/add" method="post" class="w-50">
                                <input type="hidden" name="productId" value="${product.productId}">
                                <button type="submit" class="btn btn-outline-primary w-100">Add to Cart</button>
                            </form>

                            <form action="${pageContext.request.contextPath}/buyNow" method="post" class="w-50">
                                <input type="hidden" name="productId" value="${product.productId}">
                                <button type="submit" class="btn btn-success w-100">Buy Now</button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
        </c:forEach>

        <c:if test="${empty products}">
            <div class="col-12 text-center">
                <div class="alert alert-warning">No products available currently.</div>
            </div>
        </c:if>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
