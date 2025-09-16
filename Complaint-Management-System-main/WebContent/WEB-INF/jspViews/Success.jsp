<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Success Page</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/allStyles.css">
</head>
<body>
    <div class="center success-box">
        <h2 class="success-title">✅ ${message}</h2>
        <p class="success-msg">Your operation was completed successfully.</p>
        <br>
        <a class="btn-home" href="${pageContext.request.contextPath}/index.jsp">🏠 Back to Home</a>
    </div>
</body>
</html>
