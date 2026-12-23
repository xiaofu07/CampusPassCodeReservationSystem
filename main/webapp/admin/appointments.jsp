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
    <title>Manage Appointments</title>
</head>
<body>
<h1>Manage Appointments</h1>
<a href="${pageContext.request.contextPath}/admin/index.jsp">Back to Dashboard</a>
<table border="1">
    <tr>
        <th>Appointment ID</th>
        <th>User ID</th>
        <th>Campus</th>
        <th>Appointment Time</th>
        <th>Reason</th>
        <th>Status</th>
        <th>Actions</th>
    </tr>
    <c:forEach var="appointment" items="${appointments}">
        <tr>
            <td>${appointment.appointmentId}</td>
            <td>${appointment.userId}</td>
            <td>${appointment.campus}</td>
            <td>${appointment.appointmentTime}</td>
            <td>${appointment.reason}</td>
            <td>${appointment.status}</td>
            <td>
                <form action="${pageContext.request.contextPath}/appointment" method="post">
                    <input type="hidden" name="action" value="updateStatus">
                    <input type="hidden" name="appointmentId" value="${appointment.appointmentId}">
                    <input type="hidden" name="status" value="approved">
                    <button type="submit">Approve</button>
                </form>
                <form action="${pageContext.request.contextPath}/appointment" method="post">
                    <input type="hidden" name="action" value="updateStatus">
                    <input type="hidden" name="appointmentId" value="${appointment.appointmentId}">
                    <input type="hidden" name="status" value="rejected">
                    <button type="submit">Reject</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>