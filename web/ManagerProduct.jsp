<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>ManagerProduct</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
        <link rel="stylesheet" href="assets/css/manager.css"/>
    <body>
        <!---------Task bar-------->
        <jsp:include page="Navbar.jsp"/>
        <div class="container mt-3">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h2 class="fw-bold text-dark">🍕 Pizza Management</h2>
                <button class="btn btn-success btn-create" data-bs-toggle="modal" data-bs-target="#addProductModal">
                    <i class="fa-solid fa-plus"></i> Create New
                </button>
            </div>

            <div class="card shadow-lg p-4 bg-light">
                <table class="table table-bordered table-hover text-center">
                    <thead class="table-dark text-white">
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Price</th>
                            <th>Description</th>
                            <th>ImageUrl</th>
                            <!--<th>IsPizzaOfTheWeek</th>-->
                            <th>Category</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="list" items="${requestScope.listP}">
                            <tr>
                                <td>${list.id}</td>
                                <td>${list.name}</td>
                                <td>$${list.unitPrice}</td>
                                <td class="text-wrap" style="max-width: 350px;">${list.description}</td>
                                <td class="text-wrap" style="max-width: 300px;">${list.productImage}</td>
<!--                                <td>
                                    <input type="checkbox" class="pizza-checkbox" disabled>
                                </td>-->
                                <td>${list.categoryName}</td>
                                <td>
                                    <div class="d-flex justify-content-center gap-2">
                                        <form action="load" method="post">
                                            <input type="hidden" name="action" value="edit">
                                            <input type="hidden" name="id" value="${list.id}">
                                            <button type="submit" class="btn btn-sm btn-primary">
                                                <i class="fa-solid fa-pen-to-square"></i> Edit
                                            </button>
                                        </form>

                                        <form action="load" method="post">
                                            <input type="hidden" name="action" value="details">
                                            <input type="hidden" name="id" value="${list.id}">
                                            <button type="submit" class="btn btn-sm btn-info text-white">
                                                <i class="fa-solid fa-circle-info"></i> Details
                                            </button>
                                        </form>

                                        <form action="products" method="post">
                                            <input type="hidden" name="action" value="delete">
                                            <input type="hidden" name="id" value="${list.id}">
                                            <button type="submit" class="btn btn-sm btn-danger">
                                                <i class="fa-solid fa-trash"></i> Delete
                                            </button>
                                        </form>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </div>
        
        <!--form insert product -->
        <div class="modal fade" id="addProductModal" tabindex="-1" aria-labelledby="addProductModalLabel" aria-hidden="true">
            <div class="modal-dialog modal-lg">
                <div class="modal-content shadow-lg">
                    <div class="modal-header bg-dark text-white">
                        <h5 class="modal-title fw-bold" id="addProductModalLabel">
                            <i class="fa-solid fa-pizza-slice"></i> Add New Product
                        </h5>
                        <button type="button" class="btn-close text-white" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body bg-light">
                        <form action="products" method="post">
                            <input type="hidden" name="action" value="insert">

                            <div class="row">
                                <div class="col-md-6">
                                    <div class="mb-3">
                                        <label class="form-label fw-semibold">Product Name</label>
                                        <input type="text" class="form-control shadow-sm" name="name" required>
                                    </div>
                                </div>

                                <div class="col-md-6">
                                    <div class="mb-3">
                                        <label class="form-label fw-semibold">Category</label>
                                        <select class="form-select shadow-sm" name="categoryId" required>
                                            <c:forEach var="listc" items="${listC}">
                                                <option value="${listc.categoryId}">${listc.categoryName}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                </div>
                            </div>

                            <div class="row">
                                <div class="col-md-6">
                                    <div class="mb-3">
                                        <label class="form-label fw-semibold">Supplier</label>
                                        <select class="form-select shadow-sm" name="supplierId" required>
                                            <c:forEach var="lists" items="${requestScope.listS}">
                                                <option value="${lists.supplierId}">${lists.companyName}</option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                </div>

                                <div class="col-md-6">
                                    <div class="mb-3">
                                        <label class="form-label fw-semibold">Quantity Per Unit</label>
                                        <input type="number" class="form-control shadow-sm" name="quantityPerUnit" required>
                                    </div>
                                </div>
                            </div>

                            <div class="row">
                                <div class="col-md-6">
                                    <div class="mb-3">
                                        <label class="form-label fw-semibold">Price ($)</label>
                                        <input type="number" step="0.01" class="form-control shadow-sm" name="unitPrice" required>
                                    </div>
                                </div>

                                <div class="col-md-6">
                                    <div class="mb-3">
                                        <label class="form-label fw-semibold">Image URL</label>
                                        <input type="text" class="form-control shadow-sm" name="productImage">
                                    </div>
                                </div>
                            </div>

                            <div class="mb-3">
                                <label class="form-label fw-semibold">Description</label>
                                <textarea class="form-control shadow-sm" name="description" rows="3"></textarea>
                            </div>

                            <div class="modal-footer bg-white">
                                <button type="submit" class="btn btn-success">
                                    <i class="fa-solid fa-plus"></i> Add Product
                                </button>
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">
                                    <i class="fa-solid fa-xmark"></i> Cancel
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </body>
</html>
