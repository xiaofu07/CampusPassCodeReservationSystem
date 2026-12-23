package com.reservation.control;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.reservation.dao.LogDao;
import com.reservation.model.Log;
import java.util.List;

public class LogServlet extends HttpServlet {
    private LogDao logDao = new LogDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("view".equals(action)) {
            int userId = Integer.parseInt(request.getParameter("userId"));
            List<Log> logs = logDao.getLogsByUserId(userId);
            request.setAttribute("logs", logs);
            request.getRequestDispatcher("/admin/logs.jsp").forward(request, response);
        }
    }
}