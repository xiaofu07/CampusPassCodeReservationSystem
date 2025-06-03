<%--
  Created by IntelliJ IDEA.
  User: gg
  Date: 2025/6/3
  Time: 16:50
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Departments</title>
</head>
<body>
<h1>Manage Departments</h1>
<a href="index.jsp">Back to Dashboard</a>
<form action="department" method="post">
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
                <a href="department?action=edit&departmentId=${department.departmentId}">Edit</a>
                <a href="department?action=delete&departmentId=${department.departmentId}">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>