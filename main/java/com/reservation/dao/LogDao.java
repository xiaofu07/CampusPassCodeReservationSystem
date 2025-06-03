package com.reservation.dao;

import com.reservation.model.Log;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LogDao extends BaseDao {

    public boolean addLog(Log log) {
        String sql = "INSERT INTO log (user_id, log_type, log_description, log_time) VALUES (?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, log.getUserId());
            pstmt.setString(2, log.getLogType());
            pstmt.setString(3, log.getLogDescription());
            pstmt.setString(4, log.getLogTime());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Log> getLogsByUserId(int userId) {
        String sql = "SELECT * FROM log WHERE user_id = ?";
        List<Log> logs = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Log log = new Log();
                    log.setLogId(rs.getInt("log_id"));
                    log.setUserId(rs.getInt("user_id"));
                    log.setLogType(rs.getString("log_type"));
                    log.setLogDescription(rs.getString("log_description"));
                    log.setLogTime(rs.getString("log_time"));
                    logs.add(log);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return logs;
    }
}