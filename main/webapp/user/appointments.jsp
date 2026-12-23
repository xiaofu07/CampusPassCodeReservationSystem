<%--
  Created by IntelliJ IDEA.
  User: gg
  Date: 2025/6/3
  Time: 16:34
  To change this template use File | Settings | File Templates.
--%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Appointments</title>
</head>
<body>
<h1>Appointments</h1>
<form action="${pageContext.request.contextPath}/appointment" method="post">
    <input type="hidden" name="action" value="add">
    <input type="hidden" name="userId" value="${sessionScope.user.userId}">
    <label for="campus">Campus:</label>
    <input type="text" id="campus" name="campus" required><br>
    <label for="appointmentTime">Appointment Time:</label>
    <input type="datetime-local" id="appointmentTime" name="appointmentTime" required><br>
    <label for="reason">Reason:</label>
    <input type="text" id="reason" name="reason"><br>
    <button type="submit">Add Appointment</button>
</form>
<h2>Your Appointments</h2>
<table border="1">
    <tr>
        <th>Appointment ID</th>
        <th>Campus</th>
        <th>Appointment Time</th>
        <th>Reason</th>
        <th>Status</th>
    </tr>
    <c:forEach var="appointment" items="${appointments}">
        <tr>
            <td>${appointment.appointmentId}</td>
            <td>${appointment.campus}</td>
            <td>${appointment.appointmentTime}</td>
            <td>${appointment.reason}</td>
            <td>${appointment.status}</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>