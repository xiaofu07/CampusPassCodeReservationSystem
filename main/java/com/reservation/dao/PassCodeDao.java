package com.reservation.dao;
import com.reservation.model.PassCode;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassCodeDao extends BaseDao{

    public boolean generatePassCode(PassCode passCode) {
        String sql = "INSERT INTO pass_code (user_id, pass_code, validity) VALUES (?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, passCode.getUserId());
            pstmt.setString(2, passCode.getPassCode());
            pstmt.setString(3, passCode.getValidity());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<PassCode> getPassCodesByUserId(int userId) {
        String sql = "SELECT * FROM pass_code WHERE user_id = ?";
        List<PassCode> passCodes = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    PassCode passCode = new PassCode();
                    passCode.setPassCodeId(rs.getInt("pass_code_id"));
                    passCode.setUserId(rs.getInt("user_id"));
                    passCode.setPassCode(rs.getString("pass_code"));
                    passCode.setValidity(rs.getString("validity"));
                    passCodes.add(passCode);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return passCodes;
    }
}