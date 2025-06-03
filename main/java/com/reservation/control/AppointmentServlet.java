package com.reservation.control;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.reservation.dao.AppointmentDao;
import com.reservation.model.Appointment;

public class AppointmentServlet extends HttpServlet {
    private AppointmentDao appointmentDao = new AppointmentDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("viewAll".equals(action)) {
            List<Appointment> appointments = appointmentDao.getAllAppointments();
            request.setAttribute("appointments", appointments);
            request.getRequestDispatcher("/admin/appointments.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            int userId = Integer.parseInt(request.getParameter("userId"));
            String campus = request.getParameter("campus");
            String appointmentTime = request.getParameter("appointmentTime");
            String reason = request.getParameter("reason");
            String status = "pending";

            Appointment appointment = new Appointment();
            appointment.setUserId(userId);
            appointment.setCampus(campus);
            appointment.setAppointmentTime(appointmentTime);
            appointment.setReason(reason);
            appointment.setStatus(status);

            if (appointmentDao.addAppointment(appointment)) {
                response.sendRedirect("user/appointments.jsp");
            } else {
                response.sendRedirect("user/appointments.jsp?error=true");
            }
        } else if ("view".equals(action)) {
            int userId = Integer.parseInt(request.getParameter("userId"));
            List<Appointment> appointments = appointmentDao.getAppointmentsByUserId(userId);
            request.setAttribute("appointments", appointments);
            request.getRequestDispatcher("user/appointments.jsp").forward(request, response);
        }
    }
}