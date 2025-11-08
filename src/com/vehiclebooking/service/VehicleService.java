package com.vehiclebooking.service;

import com.vehiclebooking.dao.VehicleDAO;
import com.vehiclebooking.model.Vehicle;
import java.util.List;
import java.util.Scanner;

public class VehicleService {
    private VehicleDAO vehicleDAO = new VehicleDAO();
    private Scanner sc = new Scanner(System.in);

    public void addVehicle(int userId) {
        Vehicle v = new Vehicle();
        v.setUserId(userId);

        System.out.print("Enter vehicle number: ");
        v.setVehicleNumber(sc.nextLine());

        System.out.print("Enter vehicle type (Car/Bike): ");
        v.setVehicleType(sc.nextLine());

        System.out.print("Enter vehicle model: ");
        v.setModel(sc.nextLine());

        if (vehicleDAO.addVehicle(v))
            System.out.println("Vehicle added successfully!");
        else
            System.out.println("Failed to add vehicle!");
    }

    public void viewVehicles(int userId) {
        List<Vehicle> list = vehicleDAO.getVehiclesByUser(userId);
        if (list.isEmpty()) {
            System.out.println("No vehicles found!");
            return;
        }
        System.out.println("\n--- Your Vehicles ---");
        for (Vehicle v : list) {
            System.out.println("ID: " + v.getVehicleId() +
                               " | Number: " + v.getVehicleNumber() +
                               " | Type: " + v.getVehicleType() +
                               " | Model: " + v.getModel());
        }
    }

    public void deleteVehicle(int userId) {
        viewVehicles(userId);
        System.out.print("Enter Vehicle ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (vehicleDAO.deleteVehicle(id))
            System.out.println("Vehicle deleted successfully!");
        else
            System.out.println("Failed to delete vehicle!");
    }
}
