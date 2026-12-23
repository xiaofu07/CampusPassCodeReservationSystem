package com.reservation.control;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.reservation.dao.PassCodeDao;
import com.reservation.model.PassCode;
import java.util.List;

public class PassCodeServlet extends HttpServlet {
    private PassCodeDao passCodeDao = new PassCodeDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("view".equals(action)) {
            int userId = Integer.parseInt(request.getParameter("userId"));
            List<PassCode> passCodes = passCodeDao.getPassCodesByUserId(userId);
            request.setAttribute("passCodes", passCodes);
            request.getRequestDispatcher("/user/passCodes.jsp").forward(request, response);
        }
    }
}