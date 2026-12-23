<%--
  Created by IntelliJ IDEA.
  User: gg
  Date: 2025/6/3
  Time: 16:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Dashboard</title>
</head>
<body>
<h1>Welcome, ${sessionScope.user.name}</h1>
<a href="${pageContext.request.contextPath}/appointment?action=view&amp;userId=${sessionScope.user.userId}">View Appointments</a>
<a href="${pageContext.request.contextPath}/passCode?action=view&amp;userId=${sessionScope.user.userId}">View Pass Codes</a>
<a href="${pageContext.request.contextPath}/logout">Logout</a>
</body>
</html>
