<%--
  Created by IntelliJ IDEA.
  User: gg
  Date: 2025/6/3
  Time: 22:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Pass Codes</title>
</head>
<body>
<h1>Your Pass Codes</h1>
<a href="index.jsp">Back to Dashboard</a>
<table border="1">
    <tr>
        <th>Pass Code ID</th>
        <th>Pass Code</th>
        <th>Validity</th>
    </tr>
    <c:forEach var="passCode" items="${passCodes}">
        <tr>
            <td>${passCode.passCodeId}</td>
            <td>${passCode.passCode}</td>
            <td>${passCode.validity}</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>