<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product Detail </title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
        <link rel="stylesheet" href="assets/css/detail.css"/> 
    </head> 
    <body>
        <jsp:include page="Navbar.jsp"></jsp:include>
        <div class="container mt-5">
            <div class="details-container shadow-lg p-5 bg-white rounded">
                <div class="row align-items-center">
                    <div class="col-md-5 d-flex align-items-center justify-content-center">
                        <img src="${p.productImage}" class="product-image img-fluid rounded shadow-sm" alt="${p.name}">
                    </div>
                    <div class="col-md-7">
                        <h2 class="product-title text-primary fw-bold">${p.name}</h2>
                        <p class="product-price text-success fw-bold">US $${p.unitPrice}</p>
                        <h5 class="fw-bold mt-3">
                            <i class="fa-solid fa-file-lines text-primary"></i> Description
                        </h5>
                        <p class="product-description text-muted">${p.description}</p>

                        <div class="row">
                            <div class="col-md-6">
                                <div class="mb-3">
                                    <label class="form-label fw-semibold">
                                        <i class="fa-solid fa-folder"></i> Category:
                                    </label>
                                    <c:forEach var="listc" items="${listC}">
                                        <c:if test="${listc.categoryId == p.categoryId}">
                                            <input type="text" class="form-control shadow-sm" value="${listc.categoryName}" readonly>
                                        </c:if>
                                    </c:forEach>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <div class="mb-3">
                                    <label class="form-label fw-semibold">
                                        <i class="fa-solid fa-truck"></i> Supplier:
                                    </label>
                                    <c:forEach var="lists" items="${listS}">
                                        <c:if test="${lists.supplierId == p.supplierId}">
                                            <input type="text" class="form-control shadow-sm" value="${lists.companyName}" readonly>
                                        </c:if>
                                    </c:forEach>
                                </div>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-semibold">
                                <i class="fa-solid fa-box"></i> Quantity:
                            </label>
                            <input type="number" class="form-control shadow-sm" value="${p.quantityPerUnit}" readonly>
                        </div>

                        <div class="mt-4 text-center">
                            <a href="products" class="btn btn-secondary btn-action px-4">
                                <i class="fa-solid fa-arrow-left"></i> Back
                            </a>
                        </div>
                    </div>
                </div>
            </div>
        </div>

</html>
