<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Exception Handler Page</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/allStyles.css">
</head>
<body>
    <div class="center error-box">
        <h2>⚠️ Generalized Exception Handler</h2>
        <p class="error-message">An error has occurred:</p>
        <p class="error-detail">${message}</p>
        <hr>
        <a class="btn-home" href="${pageContext.request.contextPath}/index.jsp">🏠 Go Back Home</a>
    </div>
</body>
</html>
