package com.reservation.control;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.reservation.model.User;
import com.reservation.dao.UserDao;

public class RegisterServlet extends HttpServlet {
    private UserDao userDao = new UserDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String name = request.getParameter("name");
        String idCard = request.getParameter("idCard");
        String phone = request.getParameter("phone");
        String role = "user";

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setName(name);
        user.setIdCard(idCard);
        user.setPhone(phone);
        user.setRole(role);

        if (userDao.registerUser(user)) {
            response.sendRedirect("login.jsp");
        } else {
            response.sendRedirect("register.jsp?error=true");
        }
    }
}