<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="BookStore.Service.BookStoreServiceImpl" %>

<%
    if(session == null || session.getAttribute("email") == null){
        response.sendRedirect(request.getContextPath()+"/login");
        return;
    }
    String username = (String)session.getAttribute("username");
    String role = (String)session.getAttribute("role");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Book</title>

<link 
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" 
    rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

    <a href="home" class="btn btn-secondary mb-3">⬅ Back to Home</a>

    <div class="card shadow">
        <div class="card-body">

            <h3 class="mb-4 text-center">➕ Add Book</h3>
            <div id="errorMsg" class="alert alert-danger d-none"></div>

            <form 
                action="${pageContext.request.contextPath}/addBooks"
                method="post"
                enctype="multipart/form-data"
                onsubmit="return validateBookForm()">
                <div class="mb-3">
                    <label class="form-label">Title</label>
                    <input type="text" name="title" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Author</label>
                    <input type="text" name="author" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Category</label>
                    <input type="text" name="category" class="form-control" required>
                </div>
                <div class="mb-3">
                    <label class="form-label">Upload PDF</label>
                    <input 
                        type="file" 
                        name="pdfData" 
                        class="form-control"
                        accept="application/pdf"
                        required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Rating</label>
                    <input 
                        type="number" 
                        name="rating" 
                        class="form-control"
                        min="1"
                        max="5"
                        step="0.1"
                        placeholder="1.0 to 5.0 (e.g., 4.6)">
                </div>
                <div class="mb-3">
                	<label class="form-label">Price</label>
                	<input
                		type="number"
                		name="amount"
                		class="form-control"
                		step="any"
                		/>
                </div>

                <button type="submit" class="btn btn-success w-30">
                    Add Book
                </button>

            </form>
        </div>
    </div>

</div>
 
<script>
function validateBookForm() {

    const title = document.querySelector('input[name="title"]').value.trim();
    const author = document.querySelector('input[name="author"]').value.trim();
    const category = document.querySelector('input[name="category"]').value.trim();
    const rating = document.querySelector('input[name="rating"]').value;
    const fileInput = document.querySelector('input[name="pdfData"]');
    const errorDiv = document.getElementById("errorMsg");

    errorDiv.classList.add("d-none");
    errorDiv.innerHTML = "";

    if (title === "") {
        showError("Title is required");
        return false;
    }

    if (author === "") {
        showError("Author is required");
        return false;
    }

    if (category === "") {
        showError("Category is required");
        return false;
    }

    if (fileInput.files.length === 0) {
        showError("Please upload a PDF file");
        return false;
    }

    const file = fileInput.files[0];
    if (file.type !== "application/pdf") {
        showError("Only PDF files are allowed");
        return false;
    }

    if (rating !== "") {
        const ratingValue = parseFloat(rating);
        if (ratingValue < 1 || ratingValue > 5) {
            showError("Rating must be between 1.0 and 5.0");
            return false;
        }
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
