package com.tripmate.features.admin;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.User;
import com.tripmate.features.hotel.HotelView;
import com.tripmate.features.vehicle.VehicleView;
import com.tripmate.util.ConsoleInput;
import com.tripmate.util.ParseHelper;

import java.util.List;
import java.util.Scanner;

public class AdminHomeView {

    private final AdminHomeModel adminModel;
    private final Scanner scanner;
    private final VehicleView vehicleView;
    private final HotelView hotelView;

    public AdminHomeView() {
        this.adminModel = new AdminHomeModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.vehicleView = new VehicleView();
        this.hotelView = new HotelView();
    }

    public void init() {
        while (true) {
            System.out.println();
            System.out.println("Admin Menu");
            System.out.println("1. Manage Users");
            System.out.println("2. Manage Vehicles");
            System.out.println("3. Manage Hotels");
            System.out.println("4. View All Bookings");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    manageUsers();
                    break;
                case "2":
                    vehicleView.manageVehicles();
                    break;
                case "3":
                    hotelView.manageHotels();
                    break;
                case "4":
                    viewAllBookings();
                    break;
                case "5":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void manageUsers() {
        List<User> users = adminModel.getAllUsers();
        System.out.println("\nUsers List:");
        for (User user : users) {
            String dobStr = ParseHelper.formatDate(user.getDateOfBirth());
            String phoneStr = user.getPhoneNumber() != null ? user.getPhoneNumber() : "-";
            System.out.println("ID: " + user.getId() + " | Name: " + user.getName() + " | Email: " + user.getEmail() + 
                               " | Phone: " + phoneStr + " | DOB: " + dobStr + " | Role: " + user.getRole());
        }
        System.out.print("\nEnter User ID to delete (or 0 to go back): ");
        String input = scanner.nextLine().trim();
        Integer id = ParseHelper.parseNonNegativeInt(input);
        if (id != null && id > 0) {
            System.out.print("Are you sure you want to delete user with ID " + id + "? (Y/N): ");
            if (ParseHelper.isYes(scanner.nextLine())) {
                adminModel.deleteUser(id.longValue());
                System.out.println("User deleted if existed.");
            } else {
                System.out.println("Deletion cancelled.");
            }
        }
    }

    private void viewAllBookings() {
        List<Booking> bookings = adminModel.getAllBookings();
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("\nAll Bookings:");
        for (Booking b : bookings) {
            System.out.println("ID: " + b.getId() + " | User ID: " + b.getUserId() + " | Type: " + b.getType() + " | Item ID: " + b.getItemId() + " | Amount: " + b.getTotalAmount() + " | Status: " + b.getStatus());
        }
    }
}
