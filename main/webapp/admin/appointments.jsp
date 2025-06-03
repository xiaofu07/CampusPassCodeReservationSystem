<%--
  Created by IntelliJ IDEA.
  User: gg
  Date: 2025/6/3
  Time: 16:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Manage Appointments</title>
</head>
<body>
<h1>Manage Appointments</h1>
<a href="index.jsp">Back to Dashboard</a>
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
                <a href="appointment?action=approve&appointmentId=${appointment.appointmentId}">Approve</a>
                <a href="appointment?action=reject&appointmentId=${appointment.appointmentId}">Reject</a>
            </td>
        </tr>
    </c:forEach>
</table>
</body>
</html>