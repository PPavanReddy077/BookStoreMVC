<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<!-- Bootstrap CSS -->
<link 
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" 
    rel="stylesheet">

</head>

<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center min-vh-100">
    <div class="card shadow p-4" style="width:100%; max-width:420px;">

        <h3 class="text-center mb-4">📝 Register</h3>

        <!-- Error Message -->
        <div id="errorMsg" class="alert alert-danger d-none"></div>

        <form 
            action="${pageContext.request.contextPath}/registerUser" 
            method="post"
            onsubmit="return validateRegister()">

            <div class="mb-3">
                <label class="form-label">Enter Name</label>
                <input type="text" name="username" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Enter Email</label>
                <input type="email" name="email" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Enter Password</label>
                <input type="password" name="password" class="form-control" required>
            </div>

            <button type="submit" class="btn btn-success w-100">
                Register
            </button>

        </form>

    </div>
</div>

<!-- JavaScript Validation -->
<script>
function validateRegister() {

    const username = document.querySelector('input[name="username"]').value.trim();
    const email = document.querySelector('input[name="email"]').value.trim();
    const password = document.querySelector('input[name="password"]').value.trim();
    const errorDiv = document.getElementById("errorMsg");

    errorDiv.classList.add("d-none");
    errorDiv.innerHTML = "";

    if (username === "") {
        showError("Name is required");
        return false;
    }

    if (email === "") {
        showError("Email is required");
        return false;
    }

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;
    if (!emailPattern.test(email)) {
        showError("Enter a valid email address");
        return false;
    }

    if (password === "") {
        showError("Password is required");
        return false;
    }

    if (password.length < 6) {
        showError("Password must be at least 6 characters");
        return false;
    }

    return true;
}

function showError(msg) {
    const errorDiv = document.getElementById("errorMsg");
    errorDiv.innerHTML = msg;
    errorDiv.classList.remove("d-none");
}
</script>

</body>
</html>
