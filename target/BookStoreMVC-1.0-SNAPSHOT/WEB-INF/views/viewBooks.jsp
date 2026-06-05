<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, BookStore.Beans.Book" %>

<%
    if(session == null || session.getAttribute("email") == null){
        response.sendRedirect(request.getContextPath()+"/login");
        return;
    }

    String email = (String)session.getAttribute("email");
    String role = (String)session.getAttribute("role");

    String updated = request.getParameter("updated");
    String deleted = request.getParameter("deleted");
    String added = request.getParameter("added");
    String errMsg = (String) request.getAttribute("errorMsg");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>View Books - BookStore</title>

<link 
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" 
    rel="stylesheet">
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">

<script src="https://cdnjs.cloudflare.com/ajax/libs/pdf.js/3.11.174/pdf.min.js"></script>
<script>
pdfjsLib.GlobalWorkerOptions.workerSrc =
  "https://cdnjs.cloudflare.com/ajax/libs/pdf.js/3.11.174/pdf.worker.min.js";
</script>

<style>
/* Custom Color Scheme */
:root {
    --primary-color: #2c3e50;
    --secondary-color: #3498db;
    --accent-color: #e74c3c;
    --success-color: #27ae60;
    --warning-color: #f39c12;
    --light-bg: #f8f9fa;
    --card-shadow: 0 2px 8px rgba(0,0,0,0.08);
    --hover-shadow: 0 4px 16px rgba(0,0,0,0.12);
}

body {
    background: linear-gradient(135deg, #edeef3e8 0%, #f2f0f4 100%);
    min-height: 100vh;
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    padding-bottom: 50px;
}

/* Header Styling */
.page-header {
    background: white;
    border-radius: 15px;
    padding: 25px 30px;
    box-shadow: var(--card-shadow);
    margin-bottom: 30px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    flex-wrap: wrap;
    gap: 15px;
}

.page-header h2 {
    color: var(--primary-color);
    font-weight: 700;
    margin: 0;
    font-size: 2rem;
}

.page-header .btn {
    padding: 10px 25px;
    border-radius: 25px;
    font-weight: 600;
    transition: all 0.3s ease;
}

.page-header .btn:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 8px rgba(0,0,0,0.2);
}

/* Alert Styling */
.alert {
    border-radius: 12px;
    border: none;
    padding: 15px 20px;
    margin-bottom: 25px;
    font-weight: 500;
    box-shadow: var(--card-shadow);
    animation: slideIn 0.5s ease;
}

@keyframes slideIn {
    from {
        opacity: 0;
        transform: translateY(-20px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

.alert-success {
    background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
    color: white;
}

.alert-danger {
    background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
    color: white;
}

.alert-info {
    background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
    color: white;
}

/* Book List Card - Horizontal Layout */
.book-list-card {
    background: white;
    border-radius: 15px;
    padding: 20px;
    margin-bottom: 20px;
    box-shadow: var(--card-shadow);
    transition: all 0.3s ease;
    display: flex;
    align-items: center;
    gap: 20px;
}

.book-list-card:hover {
    box-shadow: var(--hover-shadow);
    transform: translateY(-3px);
}

/* Book Cover/Thumbnail */
.book-cover {
    width: 120px;
    height: 160px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    border-radius: 10px;
    display: flex;
    align-items: center;
    justify-content: center;
    color: white;
    font-size: 3rem;
    flex-shrink: 0;
    box-shadow: 0 4px 12px rgba(0,0,0,0.15);
    position: relative;
    overflow: hidden;
}

.book-cover::before {
    content: '';
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    background: linear-gradient(135deg, rgba(255,255,255,0.1) 0%, rgba(255,255,255,0) 100%);
}

.book-cover i {
    position: relative;
    z-index: 1;
}

/* Book Info Section */
.book-info {
    flex: 1;
    min-width: 0;
}

.book-title {
    font-size: 1.4rem;
    font-weight: 700;
    color: var(--primary-color);
    margin-bottom: 8px;
    line-height: 1.3;
}

.book-author {
    font-size: 1rem;
    color: #666;
    margin-bottom: 12px;
}

.book-author i {
    margin-right: 5px;
}

.book-meta {
    display: flex;
    align-items: center;
    gap: 20px;
    flex-wrap: wrap;
}

.meta-item {
    display: inline-flex;
    align-items: center;
    gap: 5px;
    font-size: 0.95rem;
}

.category-badge {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: white;
    padding: 5px 15px;
    border-radius: 20px;
    font-weight: 600;
    font-size: 0.85rem;
}

.rating-display {
    color: #f39c12;
    font-weight: 700;
    font-size: 1.1rem;
}

.price-display {
    background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
    color: white;
    padding: 8px 18px;
    border-radius: 25px;
    font-weight: 700;
    font-size: 1.15rem;
}

.book-id-badge {
    background: #e9ecef;
    color: #495057;
    padding: 4px 10px;
    border-radius: 15px;
    font-weight: 600;
    font-size: 0.8rem;
}

/* Action Buttons */
.book-actions {
    display: flex;
    flex-wrap: wrap;
    gap: 8px;
    margin-top: 15px;
}

.btn-action {
    padding: 10px 20px;
    border-radius: 8px;
    font-size: 0.9rem;
    font-weight: 600;
    transition: all 0.3s ease;
    border: none;
    display: inline-flex;
    align-items: center;
    gap: 6px;
}

.btn-action i {
    font-size: 1rem;
}

.btn-read {
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: white;
}

.btn-read:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(102, 126, 234, 0.4);
    color: white;
}

.btn-download {
    background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
    color: white;
}

.btn-download:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(17, 153, 142, 0.4);
    color: white;
}

.btn-rate {
    background: linear-gradient(135deg,  #e1f28e 0%, #e9ef7f 100%);
    color: black;
}

.btn-rate:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(240, 147, 251, 0.4);
    color: white;
}

.btn-edit {
    background: linear-gradient(135deg, #ffecd2 0%, #fcb69f 100%);
    color: #333;
}

.btn-edit:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(252, 182, 159, 0.4);
}

.btn-delete {
    background: linear-gradient(135deg, #ff9a9e 0%, #fad0c4 100%);
    color: #333;
}

.btn-delete:hover {
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(255, 154, 158, 0.4);
}

/* Admin Actions Separator */
.admin-actions {
    display: flex;
    gap: 8px;
    padding-top: 10px;
    margin-top: 10px;
    border-top: 2px dashed #e9ecef;
}

/* PDF Modal Styling */
#pdfModal {
    display: none;
    position: fixed;
    inset: 0;
    background: rgba(0,0,0,0.95);
    z-index: 9999;
    backdrop-filter: blur(10px);
}

#pdfBox {
    width: 90%;
    max-width: 1200px;
    height: 90%;
    margin: 2% auto;
    background: linear-gradient(135deg,  #f9fafc 0%, #eeeff2 100%);
    position: relative;
    border-radius: 20px;
    box-shadow: 0 20px 60px rgba(0,0,0,0.5);
    overflow: hidden;
}

#closePdf {
    position: absolute;
    top: 15px;
    right: 20px;
    color: rgb(16, 15, 15);
    font-size: 32px;
    cursor: pointer;
    z-index: 10;
    width: 45px;
    height: 45px;
    display: flex;
    align-items: center;
    justify-content: center;
    background: rgba(255,255,255,0.1);
    border-radius: 50%;
    transition: all 0.3s ease;
    backdrop-filter: blur(10px);
}

#closePdf:hover {
    background: rgba(255,255,255,0.2);
    transform: rotate(90deg);
}

#pdfViewer {
    height: 100%;
    overflow-y: auto;
    padding: 60px 20px 20px;
}

#pdfViewer::-webkit-scrollbar {
    width: 12px;
}

#pdfViewer::-webkit-scrollbar-track {
    background: rgba(255,255,255,0.1);
}

#pdfViewer::-webkit-scrollbar-thumb {
    background: rgba(255,255,255,0.3);
    border-radius: 6px;
}

#pdfViewer::-webkit-scrollbar-thumb:hover {
    background: rgba(255,255,255,0.5);
}

#pdfViewer canvas {
    display: block;
    margin: 0 auto 20px;
    background: white;
    box-shadow: 0 10px 30px rgba(0,0,0,0.3);
    border-radius: 8px;
}

/* No Books Message */
.no-books {
    text-align: center;
    padding: 60px 20px;
    background: white;
    border-radius: 20px;
    box-shadow: var(--card-shadow);
}

.no-books i {
    font-size: 5rem;
    color: #ddd;
    margin-bottom: 20px;
}

.no-books h4 {
    color: var(--primary-color);
    font-weight: 600;
}

/* Loading Animation */
@keyframes pulse {
    0%, 100% {
        opacity: 1;
    }
    50% {
        opacity: 0.5;
    }
}

.loading {
    animation: pulse 1.5s ease-in-out infinite;
}

/* Responsive Design */
@media (max-width: 768px) {
    .page-header {
        text-align: center;
    }
    
    .page-header h2 {
        font-size: 1.5rem;
    }
    
    .book-list-card {
        flex-direction: column;
        text-align: center;
    }
    
    .book-cover {
        width: 100px;
        height: 140px;
        font-size: 2.5rem;
    }
    
    .book-info {
        width: 100%;
    }
    
    .book-meta {
        justify-content: center;
    }
    
    .book-actions {
        justify-content: center;
    }
    
    .admin-actions {
        justify-content: center;
    }
    
    #pdfBox {
        width: 95%;
        height: 95%;
    }
}

@media (max-width: 576px) {
    .book-title {
        font-size: 1.2rem;
    }
    
    .btn-action {
        padding: 8px 16px;
        font-size: 0.85rem;
    }
    
    .book-meta {
        gap: 10px;
    }
}
</style>

<script>

function handleRating(bookId) {
    let input = prompt("Please enter a rating (1-5):", "");

    if (input !== null && input !== "") {
        let rating = parseFloat(input);
        if (!isNaN(rating) && rating >= 1 && rating <= 5) {
            let formattedRating = rating.toFixed(1);
            window.location.href =
                "giveRating?id=" + bookId + "&rating=" + encodeURIComponent(formattedRating);
        } else {
            alert("Please enter a valid rating between 1 and 5.");
        }
    }
}


function openBook(bookId) {
    document.getElementById("pdfModal").style.display = "block";
    document.body.style.overflow = "hidden";

    const viewer = document.getElementById("pdfViewer");
    viewer.innerHTML = '<div class="text-center text-white loading"><i class="bi bi-hourglass-split" style="font-size: 3rem;"></i><p class="mt-3">Loading PDF...</p></div>';

    const url = "<%=request.getContextPath()%>/pdf/view/" + bookId;

    pdfjsLib.getDocument(url).promise.then(pdf => {
        viewer.innerHTML = "";
        for (let i = 1; i <= pdf.numPages; i++) {
            pdf.getPage(i).then(page => {
                const viewport = page.getViewport({ scale: 1.4 });
                const canvas = document.createElement("canvas");
                const ctx = canvas.getContext("2d");

                canvas.width = viewport.width;
                canvas.height = viewport.height;
                viewer.appendChild(canvas);

                page.render({ canvasContext: ctx, viewport });
            });
        }
    }).catch(error => {
        viewer.innerHTML = '<div class="text-center text-white"><i class="bi bi-exclamation-triangle" style="font-size: 3rem;"></i><p class="mt-3">Error loading PDF</p></div>';
    });
}

function closeBook() {
    document.getElementById("pdfModal").style.display = "none";
    document.body.style.overflow = "auto";
    document.getElementById("pdfViewer").innerHTML = "";
}


document.addEventListener("contextmenu", function(e) {
    if (document.getElementById("pdfModal").style.display === "block") {
        e.preventDefault();
    }
});

// Close modal on Escape key
document.addEventListener("keydown", function(e) {
    if (e.key === "Escape" && document.getElementById("pdfModal").style.display === "block") {
        closeBook();
    }
});
</script>

</head>

<body>

<div class="container mt-4">

    <!-- Page Header -->
    <div class="page-header">
        <h2><i class="bi bi-book-fill"></i> BookStore</h2>
        <a href="home" class="btn btn-secondary">
            <i class="bi bi-house-door-fill"></i> Back to Home
        </a>
    </div>

    <!-- Success/Error Messages -->
    <% if ("1".equals(added)) { %>
        <div class="alert alert-success">
            <i class="bi bi-check-circle-fill"></i> Book added successfully!
        </div>
    <% } %>

    <% if ("1".equals(updated)) { %>
        <div class="alert alert-success">
            <i class="bi bi-check-circle-fill"></i> Book updated successfully!
        </div>
    <% } %>

    <% if ("1".equals(deleted)) { %>
        <div class="alert alert-success">
            <i class="bi bi-check-circle-fill"></i> Book deleted successfully!
        </div>
    <% } %>

    <% if (errMsg != null) { %>
        <div class="alert alert-danger">
            <i class="bi bi-exclamation-triangle-fill"></i> <%= errMsg %>
        </div>
    <% } %>

    <%
        List<Book> allBooks = (List<Book>) request.getAttribute("allBooks");
        if(allBooks == null || allBooks.isEmpty()){
    %>
        <div class="no-books">
            <i class="bi bi-book"></i>
            <h4>No books found in the library</h4>
            <p class="text-muted">Check back later for new additions!</p>
        </div>
    <%
        } else {
    %>

    <!-- Books List -->
    <div class="books-container">
        <% for(Book book : allBooks){ %>
            <div class="book-list-card">
                <!-- Book Cover/Thumbnail -->
                <div class="book-cover">
                    <i class="bi bi-book-fill"></i>
                </div>

                <!-- Book Information -->
                <div class="book-info">
                    <div class="book-title"><%= book.getTitle() %></div>
                    <div class="book-author">
                        <i class="bi bi-person-fill"></i> by <%= book.getAuthor() %>
                    </div>
                    
                    <div class="book-meta">
                        <span class="book-id-badge">
                            <i class="bi bi-hash"></i> <%= book.getBookID() %>
                        </span>
                        <span class="category-badge">
                            <i class="bi bi-tag-fill"></i> <%= book.getCategory() %>
                        </span>
                        <span class="rating-display">
                            <i class="bi bi-star-fill"></i> <%= book.getRating() %>
                        </span>
                        <span class="price-display">
                            $<%= book.getPrice() %>
                        </span>
                    </div>

                    <!-- User Actions -->
                    <div class="book-actions">
                        <button 
                            class="btn btn-action btn-read"
                            onclick="openBook('<%= book.getBookID() %>')">
                            <i class="bi bi-book-half"></i> Read
                        </button>

                        <a href="pay?id=<%= book.getBookID() %>" 
                            class="btn btn-action btn-download">
                            <i class="bi bi-download"></i> Pay to Download
                        </a>
                        
                        <button 
                            class="btn btn-action btn-rate"
                            onclick="handleRating('<%= book.getBookID() %>')">
                            <i class="bi bi-star"></i> Rate
                        </button>
                    </div>

                    <!-- Admin Actions (if admin) -->
                    <% if("admin".equalsIgnoreCase(role)){ %>
                        <div class="admin-actions">
                            <a 
                                href="editBook?id=<%= book.getBookID() %>"
                                class="btn btn-action btn-edit">
                                <i class="bi bi-pencil-fill"></i> Edit
                            </a>
                            <a 
                                href="deleteBook?id=<%= book.getBookID() %>"
                                class="btn btn-action btn-delete"
                                onclick="return confirm('Are you sure you want to delete this book?');">
                                <i class="bi bi-trash-fill"></i> Delete
                            </a>
                        </div>
                    <% } %>
                </div>
            </div>
        <% } %>
    </div>

    <% } %>

</div>

<!-- PDF Modal -->
<div id="pdfModal">
    <div id="pdfBox">
        <span id="closePdf" onclick="closeBook()" title="Close (ESC)">
            <i class="bi bi-x-lg"></i>
        </span>
        <div id="pdfViewer"></div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>