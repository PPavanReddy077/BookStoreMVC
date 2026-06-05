<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="jakarta.servlet.http.*, jakarta.servlet.*" %>

<%
    if (session == null || session.getAttribute("email") == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    String username = (String) session.getAttribute("username");
    String rolE = (String) session.getAttribute("role");
    String role = (String) request.getAttribute("role");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Home</title>

    <!-- Bootstrap CSS ONLY -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">
    <div class="card shadow-sm">
        <div class="card-body">

            <h2 class="text-center mb-4">📚 Welcome to BookStore</h2>

            <p>
                Logged in as:
                <strong><%= (username != null ? username : session.getAttribute("email")) %></strong>
            </p>

            <p>
                Role:
                <strong><% 
                	role = role != null ? role:rolE;
                %>${ role  }</strong>
            </p>

            <hr>

            <h4 class="mb-3">Menu</h4>

            <ul class="list-group">

                <% if ("ADMIN".equalsIgnoreCase(role)) { %>
                    <li class="list-group-item">
                        <a href="addBookJsp" class="text-decoration-none">➕ Add Book</a>
                    </li>
                <% } %>

                <li class="list-group-item">
                    <a href="viewbooksJsp" class="text-decoration-none">📖 View Books</a>
                </li>

                <li class="list-group-item">
                    <a href="logout" class="text-decoration-none text-danger">🚪 Logout</a>
                </li>

            </ul>

            <% if ("ADMIN".equalsIgnoreCase(role)) { %>
                <p class="text-muted mt-3">
                    <em>Admin shortcuts: you can add, update or delete books.</em>
                </p>
            <% } %>

        </div>
    </div>
</div>

</body>
</html>
