<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>Complaint Details Page</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/allStyles.css">
</head>
<body>
    <div class="center">
        <h2>📋 Complaint Details</h2>

        <!-- 🔍 Search Box -->
        <input type="text" id="searchBox" class="search-box" placeholder="Search complaints...">

        <c:choose>
            <c:when test="${not empty compliants}">
                <table class="styled-table" id="complaintsTable">
                    <thead>
                        <tr>
                            <th>Complaint Id</th>
                            <th>Customer Name</th>
                            <th>Complaint Type</th>
                            <th>Description</th>
                            <th>Date of Incidence</th>
                            <th>Loss of Amount</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="compliant" items="${compliants}">
                            <tr>
                                <td align="right">${compliant.compliantId+10000}</td>
                                <td>${compliant.customerName}</td>
                                <td>${compliant.compliantTypeId}</td>
                                <td>${compliant.description}</td>
                                <td><fmt:formatDate pattern="dd-MM-yyyy" value="${compliant.dateOfIncidence}" /></td>
                                <td align="right">${compliant.amount}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>

                <!-- Pagination Controls -->
                <div class="pagination" id="pagination"></div>

            </c:when>
            <c:otherwise>
                <h3 class="info-msg">No records found...</h3>
            </c:otherwise>
        </c:choose>

        <br>
        <a class="btn-home" href="${pageContext.request.contextPath}/index.jsp">🏠 Back to Home</a>
    </div>

    <!-- 🔹 Client-side Search & Pagination Script -->
    <script>
        const rowsPerPage = 5; // Show 5 complaints per page
        let currentPage = 1;

        const table = document.getElementById("complaintsTable");
        const tbody = table ? table.querySelector("tbody") : null;
        const rows = tbody ? Array.from(tbody.getElementsByTagName("tr")) : [];
        const pagination = document.getElementById("pagination");
        const searchBox = document.getElementById("searchBox");

        function renderTable() {
            const searchTerm = searchBox.value.toLowerCase();
            const filteredRows = rows.filter(row =>
                row.innerText.toLowerCase().includes(searchTerm)
            );

            const start = (currentPage - 1) * rowsPerPage;
            const end = start + rowsPerPage;

            rows.forEach(row => row.style.display = "none");
            filteredRows.slice(start, end).forEach(row => row.style.display = "");

            renderPagination(filteredRows.length);
        }

        function renderPagination(totalRows) {
            pagination.innerHTML = "";
            const pageCount = Math.ceil(totalRows / rowsPerPage);

            for (let i = 1; i <= pageCount; i++) {
                const btn = document.createElement("button");
                btn.innerText = i;
                btn.classList.add("page-btn");
                if (i === currentPage) btn.classList.add("active");
                btn.addEventListener("click", () => {
                    currentPage = i;
                    renderTable();
                });
                pagination.appendChild(btn);
            }
        }

        if (rows.length > 0) {
            renderTable();
            searchBox.addEventListener("keyup", () => {
                currentPage = 1;
                renderTable();
            });
        }
    </script>
</body>
</html>
