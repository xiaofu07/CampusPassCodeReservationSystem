<%--
  Created by IntelliJ IDEA.
  User: gg
  Date: 2025/6/3
  Time: 22:30
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Logs</title>
</head>
<body>
<h1>System Logs</h1>
<a href="${pageContext.request.contextPath}/admin/index.jsp">Back to Dashboard</a>
<table border="1">
    <tr>
        <th>Log ID</th>
        <th>User ID</th>
        <th>Log Type</th>
        <th>Log Description</th>
        <th>Log Time</th>
    </tr>
    <c:forEach var="log" items="${logs}">
        <tr>
            <td>${log.logId}</td>
            <td>${log.userId}</td>
            <td>${log.logType}</td>
            <td>${log.logDescription}</td>
            <td>${log.logTime}</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>