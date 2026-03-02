<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>TechOuts Store</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        @media (min-width: 992px) {
            .navbar .dropdown:hover .dropdown-menu {
                display: block;
                margin-top: 0;
            }
        }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/">TechOuts</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto align-items-lg-center">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/">Home</a></li>

                <li class="nav-item dropdown">
                    <a class="nav-link dropdown-toggle" href="#" id="categoryDropdownGuest" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                        Categories
                    </a>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="categoryDropdownGuest">
                        <c:forEach var="cat" items="${categories}">
                            <li>
                                <a class="dropdown-item ${cat == currentCategory ? 'active' : ''}" href="${pageContext.request.contextPath}/?category=${cat}">
                                    ${cat == 'All' ? 'All' : (cat == 'Laptop' ? 'Laptops' : cat)}
                                </a>
                            </li>
                        </c:forEach>
                    </ul>
                </li>

                <li class="nav-item"><a class="nav-link btn btn-primary text-white ms-2" href="${pageContext.request.contextPath}/register">Register</a></li>
                <li class="nav-item"><a class="nav-link btn btn-primary text-white ms-2" href="${pageContext.request.contextPath}/login">Login</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="bg-light p-5 text-center">
    <h1>Welcome to TechOuts Store</h1>
    <p>Your one-stop shop for electronics</p>
    <a href="${pageContext.request.contextPath}/login" class="btn btn-success btn-lg">Shop Now</a>
</div>

<div class="container mt-5">
    <h2 class="text-center mb-4">Featured Products</h2>
    <div class="row g-4">
        <c:forEach var="product" items="${products}">
            <div class="col-lg-4 col-md-6">
                <div class="card h-100 shadow-sm border-0">
                    <div style="height:220px;display:flex;align-items:center;justify-content:center;background:#ffffff;padding:10px;">
                        <a href="${pageContext.request.contextPath}/product/${product.productId}">
                            <img src="${product.imageUrl}" alt="${product.productName}" style="max-height:200px;max-width:100%;object-fit:contain;">
                        </a>
                    </div>
                    <div class="card-body text-center d-flex flex-column p-3">
                        <h6 class="mb-2 fw-semibold">${product.productName}</h6>
                        <p class="text-success fw-bold mb-3">Rs ${product.price}</p>
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-primary btn-sm mt-auto">Add to Cart</a>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<footer class="bg-dark text-white text-center p-3 mt-5">Copyright 2026 TechOuts Store | Built with Spring MVC</footer>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
