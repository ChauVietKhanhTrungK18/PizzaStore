<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Cart</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
        <link rel="stylesheet" href="assets/css/cart.css"/>
    </head>
    <body>
        <jsp:include page="Navbar.jsp"/>
        <div class="container mt-5">
            <h2 class="fw-bold text-dark mb-4 text-center">🛒 Your Cart</h2>
            <c:if test="${requestScope.ordermsg!=null}">
                <div class="alert alert-success text-center" role="alert">
                    <strong>${requestScope.ordermsg}</strong>
                </div>               
            </c:if>

            <!-- Table to display cart items -->
            <div class="card shadow-sm">
                <div class="card-body">
                    <table class="table table-bordered table-hover text-center">
                        <thead class="table-dark text-white">
                            <tr>
                                <th>Product</th>
                                <th>Product Name</th>
                                <th>Unit Price</th>
                                <th>Quantity</th>
                                <th>Total</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="item" items="${listItem}">
                                <tr>
                                    <td>
                                    <img src="${item.product.productImage}" class="img-fluid imgcart" style="max-width: 200px; height: 150px; object-fit: cover;" />    
                                    </td>
                                    <td class="align-middle">${item.product.name}</td>
                                    <td class="align-middle">$${item.product.unitPrice}</td>
                                    <td class="align-middle">
                                        <!-- Form update-->
                                        <form method="post" action="cart" class="d-flex justify-content-center align-items-center">
                                            <input type="hidden" name="action" value="update" />
                                            <input type="hidden" name="productId" value="${item.product.id}" />
                                            <input class="form-control quantity-input" type="number" name="quantity" value="${item.quantity}" min="1" onchange="this.form.submit()" />
                                        </form> 
                                    </td>
                                    <td class="align-middle">$${item.product.unitPrice * item.quantity}</td>
                                    <td class="align-middle">
                                        <!-- Form remove -->
                                        <form method="post" action="cart">
                                            <input type="hidden" name="action" value="remove" />
                                            <input type="hidden" name="productId" value="${item.product.id}" />
                                            <button type="submit" class="btn btn-sm btn-danger">
                                                <i class="fa-solid fa-trash"></i> Remove
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
            <!-- Total Price -->
            <c:if test="${requestScope.ordermsg==null}">
                <div class="d-flex justify-content-end mt-3">
                    <h4>Total: $<span id="totalPrice">${sessionScope.totalPrice}</span></h4>
                </div>               
            </c:if>

            <!-- Checkout -->
            <div class="d-flex justify-content-end mt-4">
                <a href="home" class="btn btn-secondary me-2">
                    <i class="fa-solid fa-arrow-left"></i> Back to Shopping
                </a>
            <c:if test="${requestScope.ordermsg==null}">
                <form method="post" action="order">
                    <button type="submit" class="btn btn-sm btn-danger">
                       <i class="fa-solid fa-credit-card"></i> Order
                    </button>
            </form>
            </c:if>
            </div>
        </div>


    </body>
</html>
