<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
    <!-- Link to the external CSS file -->
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/allStyles.css">

    <meta charset="ISO-8859-1">
    <title>Complaint Report</title>
</head>
<body>
    <div class="center">
        <h2>Complaint Report Details</h2>
        <form:form action="getDetails.html" method="POST" modelAttribute="dateRangeBean">
            <table>
                <tr>
                    <td>From Date <div style="color: blue">[dd-MM-yyyy]</div></td>
                    <td><form:input path="fromDate" /></td>
                </tr>
                <tr>
                    <td>To Date <div style="color: blue">[dd-MM-yyyy]</div></td>
                    <td><form:input path="toDate" /></td>
                </tr>
            </table>
            <br>
            <input type="submit" value="Fetch">
        </form:form>
        <br><br>
        <a href="${pageContext.request.contextPath}/index.jsp">HOME</a>
    </div>
</body>
</html>
