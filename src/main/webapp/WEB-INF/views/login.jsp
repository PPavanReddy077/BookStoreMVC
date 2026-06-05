<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="jakarta.servlet.http.*, jakarta.servlet.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8" />
    <title>Login - E-Book Store</title>

    <link 
        href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" 
        rel="stylesheet">
</head>

<body class="bg-light">

	<%
		String error = (String)request.getAttribute("error");
		if(error != null){
	%>
	    <div class="alert alert-danger p-2 text-center" role="alert" style="font-size: 0.9rem;">
        <%= error %>
    	</div>
	<% } %>
	

    <div class="container d-flex justify-content-center align-items-center min-vh-100">
        <div class="card shadow p-4" style="width: 100%; max-width: 400px;">

            <h3 class="text-center mb-4">📚 E-Book Store Login</h3>

            <form action="${pageContext.request.contextPath}/login" method="post">

                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input 
                        type="email" 
                        name="email" 
                        class="form-control" 
                        placeholder="Enter email"
                        required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input 
                        type="password" 
                        name="password" 
                        class="form-control" 
                        placeholder="Enter password"
                        required>
                </div>

                <button type="submit" class="btn btn-primary w-100">
                    Login
                </button>

            </form>

            <hr>

            <div class="text-center">
                <span>New here?</span><br>
                <a href="register" class="btn btn-outline-success mt-2">
                    Register
                </a>
            </div>

        </div>
    </div>

</body>
</html>
