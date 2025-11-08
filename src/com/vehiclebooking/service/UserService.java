package com.vehiclebooking.service;

import com.vehiclebooking.dao.UserDAO;
import com.vehiclebooking.model.User;
import java.util.Scanner;

public class UserService {
    private UserDAO userDAO = new UserDAO();
    private Scanner sc = new Scanner(System.in);

    public void register() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.print("Enter contact number: ");
        String contact = sc.nextLine();

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setContactNo(contact);

        boolean result = userDAO.registerUser(user);

        if (result)
            System.out.println("Registration successful!");
        else
            System.out.println("Registration failed. Try again!");
    }

    public User login() {
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        User user = userDAO.loginUser(email, password);

        if (user != null)
            System.out.println("Login successful! Welcome " + user.getName());
        else
            System.out.println("Invalid email or password.");

        return user;
    }
}
