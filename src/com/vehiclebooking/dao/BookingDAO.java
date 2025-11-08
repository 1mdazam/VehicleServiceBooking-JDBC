package com.vehiclebooking.dao;

import com.vehiclebooking.model.Booking;
import com.vehiclebooking.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // Add booking
    public boolean bookService(Booking booking) {
        String query = "INSERT INTO bookings (vehicle_id, service_date, service_type, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, booking.getVehicleId());
            ps.setDate(2, booking.getServiceDate());
            ps.setString(3, booking.getServiceType());
            ps.setString(4, booking.getStatus());

            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // View all bookings for a user
    public List<Booking> getBookingsByUser(int userId) {
        List<Booking> list = new ArrayList<>();
        String query = """
            SELECT b.booking_id, b.service_date, b.service_type, b.status, v.vehicle_number
            FROM bookings b
            JOIN vehicles v ON b.vehicle_id = v.vehicle_id
            WHERE v.user_id = ?
        """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Booking booking = new Booking();
                booking.setBookingId(rs.getInt("booking_id"));
                booking.setServiceDate(rs.getDate("service_date"));
                booking.setServiceType(rs.getString("service_type"));
                booking.setStatus(rs.getString("status"));
                list.add(booking);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Cancel booking
    public boolean cancelBooking(int bookingId) {
        String query = "UPDATE bookings SET status='Cancelled' WHERE booking_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, bookingId);
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
