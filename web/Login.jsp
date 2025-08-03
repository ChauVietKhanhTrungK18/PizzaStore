<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" crossorigin="anonymous"></script>
        <link rel="stylesheet" href="assets/css/login.css"/>
    </head>
    
<body>
    <jsp:include page="Navbar.jsp" />
    <section class="p-4 p-md-5 p-xl-5">
        <div class="container d-flex justify-content-center align-items-center min-vh-100">
            <div class="card shadow-lg p-4 bg-light rounded" style="width: 100%; max-width: 480px;">
                <div class="card-body">
                    <c:if test="${msg!=null}">
                        <h4 style="color: red;text-align: center">${msg}</h4>
                    </c:if>
                    <h3 class="text-center mb-4 text-primary">Log in</h3>
                    <!-- Login form -->
                    <form action="login" method="post">
                        <div class="mb-4">
                            <label for="username" class="form-label">UserName <span class="text-danger">*</span></label>
                            <input type="text" class="form-control" name="username" id="username" placeholder="Enter your username" value="${username}" required>
                        </div>
                        <div class="mb-4">
                            <label for="password" class="form-label">Password <span class="text-danger">*</span></label>
                            <input type="password" class="form-control" name="password" id="password" placeholder="Enter your password" value="${password}" required>
                        </div>
                        <div class="mb-4 form-check">
                            <input class="form-check-input" type="checkbox" value="" name="remember_me" id="remember_me">
                            <label class="form-check-label text-secondary" for="remember_me">
                                Keep me logged in
                            </label>
                        </div>
                        <div class="d-grid">
                            <button class="btn btn-primary btn-lg" type="submit">Log in now</button>
                        </div>
                        <div class="text-center mt-4">
                            <a href="Register.jsp" class="link-secondary text-decoration-none">Create new account</a>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </section>
</body>
</html>
