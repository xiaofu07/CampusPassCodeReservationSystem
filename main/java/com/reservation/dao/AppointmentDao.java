package com.reservation.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.reservation.model.Appointment;

public class AppointmentDao extends BaseDao{

    public boolean addAppointment(Appointment appointment) {
        String sql = "INSERT INTO appointment (user_id, campus, appointment_time, reason, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, appointment.getUserId());
            pstmt.setString(2, appointment.getCampus());
            pstmt.setString(3, appointment.getAppointmentTime());
            pstmt.setString(4, appointment.getReason());
            pstmt.setString(5, appointment.getStatus());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateAppointmentStatus(int appointmentId, String status) {
        String sql = "UPDATE appointment SET status = ? WHERE appointment_id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, status);
            pstmt.setInt(2, appointmentId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Appointment> getAppointmentsByUserId(int userId) {
        String sql = "SELECT * FROM appointment WHERE user_id = ?";
        List<Appointment> appointments = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setUserId(rs.getInt("user_id"));
                    appointment.setCampus(rs.getString("campus"));
                    appointment.setAppointmentTime(rs.getString("appointment_time"));
                    appointment.setReason(rs.getString("reason"));
                    appointment.setStatus(rs.getString("status"));
                    appointments.add(appointment);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }

    public List<Appointment> getAllAppointments() {
        String sql = "SELECT * FROM appointment";
        List<Appointment> appointments = new ArrayList<>();
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Appointment appointment = new Appointment();
                    appointment.setAppointmentId(rs.getInt("appointment_id"));
                    appointment.setUserId(rs.getInt("user_id"));
                    appointment.setCampus(rs.getString("campus"));
                    appointment.setAppointmentTime(rs.getString("appointment_time"));
                    appointment.setReason(rs.getString("reason"));
                    appointment.setStatus(rs.getString("status"));
                    appointments.add(appointment);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return appointments;
    }
}