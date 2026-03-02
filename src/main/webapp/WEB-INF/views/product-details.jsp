<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Product Details</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>
<body class="bg-light">
<div class="container d-flex justify-content-center align-items-center"
     style="min-height: 90vh;">
    <div class="card shadow-lg border-0 rounded-4"
         style="max-width: 900px; width: 100%;">
        <div class="row g-0">
            <!-- IMAGE SIDE -->
            <div class="col-md-6 bg-white d-flex align-items-center justify-content-center p-4"
                 style="border-top-left-radius: 1rem;
                        border-bottom-left-radius: 1rem;">

                <img src="${product.imageUrl}"
                     alt="${product.productName}"
                     style="max-height: 350px;
                            max-width: 100%;
                            object-fit: contain;">
            </div>

            <!-- DETAILS SIDE -->
            <div class="col-md-6 p-5 d-flex flex-column justify-content-center">

                <h2 class="fw-bold mb-3">
                    ${product.productName}
                </h2>

                <h3 class="text-success fw-bold mb-4">
                    ₹ ${product.price}
                </h3>

                <p class="text-muted mb-4">
                    ${product.description}
                </p>
                <form action="${pageContext.request.contextPath}/cart/add" method="post">
                    <input type="hidden" name="productId" value="${product.productId}">
                    <button type="submit"
                            class="btn btn-primary btn-lg w-100 rounded-3">
                        Add to Cart
                    </button>
                </form>
                <a href="${pageContext.request.contextPath}/home"
                   class="btn btn-outline-secondary mt-3">
                    Back to Dashboard
                </a>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>