package com.reservation.control;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.reservation.model.Department;
import com.reservation.dao.DepartmentDao;
import java.util.List;

public class DepartmentServlet extends HttpServlet {
    private DepartmentDao departmentDao = new DepartmentDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("add".equals(action)) {
            String departmentName = request.getParameter("departmentName");
            String departmentType = request.getParameter("departmentType");

            Department department = new Department();
            department.setDepartmentName(departmentName);
            department.setDepartmentType(departmentType);

            if (departmentDao.addDepartment(department)) {
                response.sendRedirect(request.getContextPath() + "/department");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/departments.jsp?error=true");
            }
        } else if ("edit".equals(action)) {
            int departmentId = Integer.parseInt(request.getParameter("departmentId"));
            String departmentName = request.getParameter("departmentName");
            String departmentType = request.getParameter("departmentType");

            Department department = new Department();
            department.setDepartmentId(departmentId);
            department.setDepartmentName(departmentName);
            department.setDepartmentType(departmentType);

            if (departmentDao.updateDepartment(department)) {
                response.sendRedirect(request.getContextPath() + "/department");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/departments.jsp?error=true");
            }
        } else if ("delete".equals(action)) {
            int departmentId = Integer.parseInt(request.getParameter("departmentId"));
            if (departmentDao.deleteDepartment(departmentId)) {
                response.sendRedirect(request.getContextPath() + "/department");
            } else {
                response.sendRedirect(request.getContextPath() + "/admin/departments.jsp?error=true");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Department> departments = departmentDao.getAllDepartments();
        request.setAttribute("departments", departments);
        request.getRequestDispatcher("/admin/departments.jsp").forward(request, response);
    }
}