package com.vehiclebooking;

import com.vehiclebooking.model.User;
import com.vehiclebooking.service.UserService;
import com.vehiclebooking.service.VehicleService;
import com.vehiclebooking.service.BookingService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserService userService = new UserService();
        VehicleService vehicleService = new VehicleService();
        BookingService bookingService = new BookingService();
        User currentUser = null;

        while (true) {
            System.out.println("\n=== VEHICLE SERVICE BOOKING SYSTEM ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Register new user
                    userService.register();
                    break;

                case 2:
                    // Login user
                    currentUser = userService.login();

                    // If login successful, show dashboard
                    if (currentUser != null) {
                        int subChoice;
                        do {
                            System.out.println("\n--- USER DASHBOARD ---");
                            System.out.println("1. Add Vehicle");
                            System.out.println("2. View My Vehicles");
                            System.out.println("3. Delete Vehicle");
                            System.out.println("4. Book Service");
                            System.out.println("5. View My Bookings");
                            System.out.println("6. Cancel Booking");
                            System.out.println("7. Logout");
                            System.out.print("Enter your choice: ");

                            subChoice = sc.nextInt();
                            sc.nextLine(); // consume newline

                            switch (subChoice) {
                                case 1 -> vehicleService.addVehicle(currentUser.getUserId());
                                case 2 -> vehicleService.viewVehicles(currentUser.getUserId());
                                case 3 -> vehicleService.deleteVehicle(currentUser.getUserId());
                                case 4 -> bookingService.bookService(currentUser.getUserId());
                                case 5 -> bookingService.viewBookings(currentUser.getUserId());
                                case 6 -> bookingService.cancelBooking(currentUser.getUserId());
                                case 7 -> System.out.println("Logging out...");
                                default -> System.out.println("Invalid choice! Try again.");
                            }
                        } while (subChoice != 7);
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using Vehicle Service Booking System!");
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
}
