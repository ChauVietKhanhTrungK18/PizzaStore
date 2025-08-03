<%@ page contentType="text/html; charset=UTF-8" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<head>
    <link rel="stylesheet" href="assets/css/navbar.css"/>
</head>
<!----- Navbar------>
<nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm fixed-top">
    <div class="container">
        <a class="navbar-brand fw-bold text-primary" href="home">
            PizzaStore<i class="fa-solid fa-pizza-slice"></i> 
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item">
                    <a class="nav-link fw-semibold text-dark" href="#">
                        <i class="fa-solid fa-utensils"></i> Pizzas
                    </a>
                </li>
                <li class="nav-item dropdown">
                    <a class="nav-link fw-semibold dropdown-toggle text-dark" href="#" id="categoriesDropdown" data-bs-toggle="dropdown">
                       Categories
                    </a>
                    <ul class="dropdown-menu">
                        <c:forEach var="c" items="${listC}">
                             <li><a class="dropdown-item" href="search?id=${c.categoryId}">${c.categoryName}</a></li>
                        </c:forEach>
                    </ul>
                </li>
                <li class="nav-item">
                    <a class="nav-link fw-semibold text-dark" href="#">
                        <i class="fa-solid fa-star"></i> Reviews
                    </a>
                </li>
                <c:if test="${sessionScope.account!=null && sessionScope.account.type==1}">
                    <li class="nav-item">
                        <a class="nav-link fw-semibold text-dark" href="Orders.jsp">
                            <i class="fa-solid fa-box"></i> Orders
                        </a>
                    </li>
                </c:if>
            </ul>
            <ul class="navbar-nav">
                
                 <!-- For admin -->
                <c:if test="${sessionScope.account!=null && sessionScope.account.type==1}">
                    <li class="nav-item">
                        <a href="products" class="nav-link text-muted">
                            <i class="fa-solid fa-cogs"></i> Admin Page
                        </a>

                    </li>
                    <li class="nav-item">
                        <span class="nav-link text-muted"><i class="fa-solid fa-user-shield"></i> Welcome, Admin</span>
                    </li>
                </c:if>
                    
                    <!-- For user -->
                <c:if test="${sessionScope.account!=null && sessionScope.account.type==2}">
                    <li class="nav-item">
                        <span class="nav-link text-muted" style="color: blue !important"><i class="fa-solid fa-user-shield"></i> Welcome ${account.username}</span>
                    </li>
                </c:if>
                <c:if test="${sessionScope.account!=null}">
                    <li class="nav-item">
                        <a class="btn btn-outline-danger px-3" href="logout">
                            <i class="fa-solid fa-sign-out-alt"></i> Log Out
                        </a>
                    </li>
                </c:if>

                <c:if test="${sessionScope.account==null}">
                    <li class="nav-item">
                        <a class="btn btn-outline-success me-2 px-3" href="Register.jsp">
                            <i class="fa-solid fa-user-plus"></i> Register
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="btn btn-primary px-3" href="login">
                            <i class="fa-solid fa-sign-in-alt"></i> Log in
                        </a>
                    </li>
                </c:if>
            </ul>
        </div>
    </div>
</nav>