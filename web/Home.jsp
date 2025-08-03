<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.2/css/all.min.css">
        <link rel="stylesheet" href="assets/css/home.css"/>
    </head>
    <body>
        <jsp:include page="Navbar.jsp"/>
        <div class="container mt-5">
            <h2 class="text-center fw-bold text-primary">🍕 Welcome to PizzaStore</h2>
            <form action="search" method="post" class="d-flex justify-content-center my-4">
                <input type="text" class="form-control w-25 me-2" name="keyword" placeholder="Search by ID, Name, or Price" value="${keyword}">
                <button class="btn btn-primary"><i class="fa-solid fa-search"></i> Search</button>
            </form>
            <div class="d-flex justify-content-end cart-btn">
                <c:if test="${sessionScope.account != null && sessionScope.account.type==2}">
                    <a href="cart" class="btn btn-danger btn-lg">
                        <i class="fa-solid fa-shopping-cart"></i> View Cart
                    </a>    
                </c:if>
        </div>
        <div class="row">
            <c:forEach var="p" items="${listP}">
                <div class="col-md-4 mb-4">
                    <div class="card shadow-lg">
                        <img src="${p.productImage}" class="card-img-top" alt="${pizza.name}">
                        <div class="card-body text-center">
                            <h5 class="card-title text-primary fw-bold">${p.name}</h5>
                            <p class="card-text text-success fw-bold">US $${p.unitPrice}</p>
                            <p class="text-muted">Category: <span class="fw-bold">${p.categoryName}</span></p>
                            <p class="text-muted">${p.description}</p>
                            <c:choose>
                                <c:when test="${sessionScope.account != null && sessionScope.account.type==2}">
                                    <form action="cart" method="post">
                                        <input type="hidden" name="action" value="insert" />
                                        <input type="hidden" name="productId" value="${p.id}" />
                                        <button type="submit" class="btn btn-warning">
                                            <i class="fa-solid fa-sign-in-alt"></i> Add Pizza
                                        </button>
                                    </form>
                                </c:when>
                                <c:when test="${sessionScope.account.type!=1}">
                                    <a href="Login.jsp" class="btn btn-warning">
                                        <i class="fa-solid fa-sign-in-alt"></i> Add Pizza
                                    </a>
                                </c:when>
                            </c:choose>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </body>
</html>
