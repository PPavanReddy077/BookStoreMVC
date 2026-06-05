<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Book</title>

<!-- Bootstrap CSS -->
<link 
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" 
    rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

    <a href="home" class="btn btn-secondary mb-3">⬅ Back to Home</a>

    <div class="card shadow">
        <div class="card-body">

            <h3 class="mb-4 text-center">✏️ Update Book</h3>

            <!-- Error Message -->
            <div id="errorMsg" class="alert alert-danger d-none"></div>

            <form 
                action="${pageContext.request.contextPath}/editBooks" 
                method="post"
                onsubmit="return validateUpdateBook()">

                <div class="mb-3">
                    <label class="form-label">Book ID</label>
                    <input 
                        type="text" 
                        name="bookID" 
                        value="${id}" 
                        class="form-control"
                        readonly>
                </div>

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

                <button type="submit" class="btn btn-warning w-35">
                    Update Book
                </button>

            </form>
        </div>
    </div>

</div>

<!-- JavaScript Validation -->
<script>
function validateUpdateBook() {

    const title = document.querySelector('input[name="title"]').value.trim();
    const author = document.querySelector('input[name="author"]').value.trim();
    const category = document.querySelector('input[name="category"]').value.trim();

    if (title === "" || author === "" || category === "") {
        alert("All fields are required");
        return false;
    }
    return true;
}
</script>

</body>
</html>
