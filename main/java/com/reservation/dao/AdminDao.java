package com.reservation.dao;

import com.reservation.model.Admin;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDao extends BaseDao {

    // 添加管理员
    public boolean addAdmin(Admin admin) throws SQLException {
        String sql = "INSERT INTO admin (username, password, name, department) VALUES (?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, admin.getUsername());
            pstmt.setString(2, admin.getPassword());
            pstmt.setString(3, admin.getName());
            pstmt.setString(4, admin.getDepartment());
            return pstmt.executeUpdate() > 0;
        }
    }

    // 根据用户名和密码查找管理员（用于登录）
    public Admin getAdminByUsernameAndPassword(String username, String password) throws SQLException {
        String sql = "SELECT * FROM admin WHERE username = ? AND password = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractAdminFromResultSet(rs);
            }
        }
        return null;
    }

    // 根据ID查找管理员
    public Admin getAdminById(int adminId) throws SQLException {
        String sql = "SELECT * FROM admin WHERE admin_id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, adminId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return extractAdminFromResultSet(rs);
            }
        }
        return null;
    }

    // 获取所有管理员
    public List<Admin> getAllAdmins() throws SQLException {
        List<Admin> admins = new ArrayList<>();
        String sql = "SELECT * FROM admin";
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                admins.add(extractAdminFromResultSet(rs));
            }
        }
        return admins;
    }

    // 更新管理员信息
    public boolean updateAdmin(Admin admin) throws SQLException {
        String sql = "UPDATE admin SET username = ?, password = ?, name = ?, department = ? WHERE admin_id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, admin.getUsername());
            pstmt.setString(2, admin.getPassword());
            pstmt.setString(3, admin.getName());
            pstmt.setString(4, admin.getDepartment());
            pstmt.setInt(5, admin.getAdminId());
            return pstmt.executeUpdate() > 0;
        }
    }

    // 删除管理员
    public boolean deleteAdmin(int adminId) throws SQLException {
        String sql = "DELETE FROM admin WHERE admin_id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, adminId);
            return pstmt.executeUpdate() > 0;
        }
    }

    // 工具方法：从结果集中提取Admin对象
    private Admin extractAdminFromResultSet(ResultSet rs) throws SQLException {
        Admin admin = new Admin();
        admin.setAdminId(rs.getInt("admin_id"));
        admin.setUsername(rs.getString("username"));
        admin.setPassword(rs.getString("password"));
        admin.setName(rs.getString("name"));
        admin.setDepartment(rs.getString("department"));
        return admin;
    }
}
