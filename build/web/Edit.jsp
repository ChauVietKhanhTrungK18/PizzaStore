<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit Product</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
        <link rel="stylesheet" href="assets/css/edit.css"/>
    </style>
    </head>
    <body>
    <div class="container d-flex justify-content-center mt-5">
        <div class="form-container shadow-lg p-4 bg-white rounded">
            <h3 class="text-center text-primary mb-4">
                <i class="fa-solid fa-pen-to-square"></i> Edit Product
            </h3>

            <form action="products" method="post">
                <input type="hidden" name="action" value="edit">
                <div class="mb-3">
                    <label class="form-label fw-semibold"><i class="fa-solid fa-hashtag"></i> Product ID</label>
                    <input type="number" class="form-control product-id shadow-sm" name="id" value="${p.id}" readonly>
                </div>
                <div class="mb-3">
                    <label class="form-label fw-semibold"><i class="fa-solid fa-tag"></i> Product Name</label>
                    <input type="text" class="form-control shadow-sm" name="name" value="${p.name}" required>
                </div>
                <div class="row">
                    <div class="col-md-6">
                        <div class="mb-3">
                            <label class="form-label fw-semibold"><i class="fa-solid fa-dollar-sign"></i> Unit Price</label>
                            <input type="number" step="0.01" class="form-control shadow-sm" name="unitPrice" value="${p.unitPrice}" required>
                        </div>
                    </div>
                    <div class="col-md-6">
                        <div class="mb-3">
                            <label class="form-label fw-semibold"><i class="fa-solid fa-boxes-stacked"></i> Quantity</label>
                            <input type="number" class="form-control quantity-input shadow-sm" name="quantityPerUnit" value="${p.quantityPerUnit}" min="1" required>
                        </div>
                    </div>
                </div>
                <div class="mb-3">
                    <label class="form-label fw-semibold"><i class="fa-solid fa-align-left"></i> Description</label>
                    <textarea class="form-control shadow-sm" name="description" rows="3" required>${p.description}</textarea>
                </div>
                <div class="mb-3">
                    <label class="form-label fw-semibold"><i class="fa-solid fa-image"></i> Image URL</label>
                    <input type="text" class="form-control shadow-sm" name="productImage" value="${p.productImage}" required>
                </div>
                <div class="mb-3">
                    <label class="form-label fw-semibold"><i class="fa-solid fa-layer-group"></i> Category</label>
                    <select class="form-select shadow-sm" name="categoryId" required>
                        <c:forEach var="listc" items="${listC}">
                            <option  value="${listc.categoryId}" ${listc.categoryId == p.categoryId ? "selected" : ""}>
                                ${listc.categoryName}
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <div class="mb-3">
                    <label class="form-label fw-semibold"><i class="fa-solid fa-truck"></i> Supplier</label>
                    <select class="form-select shadow-sm" name="supplierId" required>
                        <c:forEach var="lists" items="${listS}">
                            <option value="${lists.supplierId}" ${lists.supplierId == p.supplierId ? "selected" : ""}>
                                ${lists.companyName}
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <div class="d-flex justify-content-between mt-4">
                    <button type="submit" class="btn btn-primary btn-custom">
                        <i class="fa-solid fa-floppy-disk"></i> Update
                    </button>
                    <a href="products" class="btn btn-secondary btn-custom">
                        <i class="fa-solid fa-arrow-left"></i> Cancel
                    </a>
                </div>
            </form>
        </div>
    </div>
</body>
    
</html>
