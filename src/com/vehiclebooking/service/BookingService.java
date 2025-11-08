package com.vehiclebooking.service;

import com.vehiclebooking.dao.BookingDAO;
import com.vehiclebooking.dao.VehicleDAO;
import com.vehiclebooking.model.Booking;
import com.vehiclebooking.model.Vehicle;
import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class BookingService {
    private BookingDAO bookingDAO = new BookingDAO();
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private Scanner sc = new Scanner(System.in);

    public void bookService(int userId) {
        // Step 1: Show user’s vehicles
        List<Vehicle> vehicles = vehicleDAO.getVehiclesByUser(userId);
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found. Add a vehicle first!");
            return;
        }

        System.out.println("\n--- Your Vehicles ---");
        for (Vehicle v : vehicles) {
            System.out.println("ID: " + v.getVehicleId() + " | " + v.getVehicleNumber());
        }

        // Step 2: Choose a vehicle
        System.out.print("Enter vehicle ID to book service: ");
        int vehicleId = sc.nextInt();
        sc.nextLine();

        // Step 3: Enter booking details
        System.out.print("Enter service date (YYYY-MM-DD): ");
        String dateStr = sc.nextLine();
        System.out.print("Enter service type (General/Repair/Oil Change): ");
        String serviceType = sc.nextLine();

        Booking booking = new Booking();
        booking.setVehicleId(vehicleId);
        booking.setServiceDate(Date.valueOf(dateStr));
        booking.setServiceType(serviceType);
        booking.setStatus("Pending");

        if (bookingDAO.bookService(booking))
            System.out.println("Service booked successfully!");
        else
            System.out.println("Booking failed!");
    }

    public void viewBookings(int userId) {
        List<Booking> list = bookingDAO.getBookingsByUser(userId);
        if (list.isEmpty()) {
            System.out.println("No bookings found!");
            return;
        }

        System.out.println("\n--- Your Bookings ---");
        for (Booking b : list) {
            System.out.println("Booking ID: " + b.getBookingId() +
                    " | Date: " + b.getServiceDate() +
                    " | Type: " + b.getServiceType() +
                    " | Status: " + b.getStatus());
        }
    }

    public void cancelBooking(int userId) {
        viewBookings(userId);
        System.out.print("Enter booking ID to cancel: ");
        int bookingId = sc.nextInt();
        sc.nextLine();

        if (bookingDAO.cancelBooking(bookingId))
            System.out.println("Booking cancelled successfully!");
        else
            System.out.println("Failed to cancel booking!");
    }
}
