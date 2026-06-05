<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Downloading...</title>
</head>
<body>

<p>Your download will start shortly…</p>

<iframe src="download?id=${bookid}" style="display:none;"></iframe>

<script>
    setTimeout(() => {
        window.location.href = "viewbooksJsp";
    }, 1500);
</script>

</body>
</html>>