<%--
  Created by IntelliJ IDEA.
  User: gg
  Date: 2025/6/3
  Time: 16:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Departments</title>
</head>
<body>
<h1>Manage Departments</h1>
<a href="${pageContext.request.contextPath}/admin/index.jsp">Back to Dashboard</a>
<form action="${pageContext.request.contextPath}/department" method="post">
    <input type="hidden" name="action" value="add">
    <label for="departmentName">Department Name:</label>
    <input type="text" id="departmentName" name="departmentName" required><br>
    <label for="departmentType">Department Type:</label>
    <input type="text" id="departmentType" name="departmentType" required><br>
    <button type="submit">Add Department</button>
</form>
<table border="1">
    <tr>
        <th>Department ID</th>
        <th>Department Name</th>
        <th>Department Type</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="department" items="${departments}">
        <tr>
            <td>${department.departmentId}</td>
            <td>${department.departmentName}</td>
            <td>${department.departmentType}</td>
            <td>
                <form action="${pageContext.request.contextPath}/department" method="post">
                    <input type="hidden" name="action" value="edit">
                    <input type="hidden" name="departmentId" value="${department.departmentId}">
                    <label>Name <input type="text" name="departmentName" value="${department.departmentName}" required></label>
                    <label>Type <input type="text" name="departmentType" value="${department.departmentType}" required></label>
                    <button type="submit">Update</button>
                </form>
                <form action="${pageContext.request.contextPath}/department" method="post">
                    <input type="hidden" name="action" value="delete">
                    <input type="hidden" name="departmentId" value="${department.departmentId}">
                    <button type="submit">Delete</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>