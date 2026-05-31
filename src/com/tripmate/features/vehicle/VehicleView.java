package com.tripmate.features.vehicle;

import com.tripmate.data.dto.User;
import com.tripmate.data.dto.Vehicle;
import com.tripmate.util.ConsoleInput;
import com.tripmate.util.ParseHelper;

import java.util.List;
import java.util.Scanner;

public class VehicleView {

    private final VehicleModel vehicleModel;
    private final Scanner scanner;

    public VehicleView() {
        this.vehicleModel = new VehicleModel();
        this.scanner = ConsoleInput.getScanner();
    }

    // --- Admin Actions ---

    public void manageVehicles() {
        while (true) {
            System.out.println("\nManage Vehicles");
            System.out.println("1. List Vehicles");
            System.out.println("2. Add Vehicle");
            System.out.println("3. Update Vehicle");
            System.out.println("4. Delete Vehicle");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            if ("5".equals(choice)) break;

            switch (choice) {
                case "1":
                    listAllVehicles();
                    break;
                case "2":
                    addVehicle();
                    break;
                case "3":
                    updateVehicle();
                    break;
                case "4":
                    deleteVehicle();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void listAllVehicles() {
        List<Vehicle> vehicles = vehicleModel.getAllVehicles();
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles found.");
            return;
        }
        for (Vehicle v : vehicles) {
            String status = v.isAvailable() ? "Available" : "Rented";
            System.out.println("ID: " + v.getId() + " | Name: " + v.getName() + " | Type: " + v.getType() + " | Location: " + v.getLocation() + " | Price/Day: " + v.getPricePerDay() + " | Status: " + status);
        }
    }

    private void addVehicle() {
        String name;
        while (true) {
            System.out.print("Enter vehicle name: ");
            name = scanner.nextLine().trim();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(name)) break;
            System.out.println("Vehicle name cannot be empty.");
        }

        String type;
        while (true) {
            System.out.println("Select vehicle type:");
            System.out.println("1. Bike");
            System.out.println("2. Car");
            System.out.println("3. Van");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();
            if ("1".equals(choice)) { type = "Bike"; break; }
            if ("2".equals(choice)) { type = "Car"; break; }
            if ("3".equals(choice)) { type = "Van"; break; }
            System.out.println("Invalid choice.");
        }

        String location;
        while (true) {
            System.out.print("Enter location: ");
            location = scanner.nextLine().trim();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(location)) break;
            System.out.println("Location cannot be empty.");
        }

        Double price;
        while (true) {
            System.out.print("Enter price per day: ");
            price = ParseHelper.parseDouble(scanner.nextLine().trim());
            if (com.tripmate.util.ValidationHelper.isValidPrice(price)) break;
            System.out.println("Invalid price. Please enter a positive number.");
        }

        System.out.println("\n--- Confirm Vehicle Details ---");
        System.out.println("Name: " + name + " | Type: " + type + " | Location: " + location + " | Price/Day: " + price);
        System.out.print("Add this vehicle? (Y/N): ");

        if (ParseHelper.isYes(scanner.nextLine())) {
            Vehicle v = new Vehicle();
            v.setName(name);
            v.setType(type);
            v.setLocation(location);
            v.setPricePerDay(price);
            v.setAvailable(true);
            vehicleModel.addVehicle(v);
            System.out.println("Vehicle added.");
        } else {
            System.out.println("Action cancelled.");
        }
    }

    private void updateVehicle() {
        System.out.print("Enter vehicle ID to update: ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id == null) {
            System.out.println("Invalid ID.");
            return;
        }

        Vehicle existing = vehicleModel.getVehicleById(id.longValue());
        if (existing == null) {
            System.out.println("Vehicle not found.");
            return;
        }

        String name;
        while (true) {
            System.out.print("Enter new name [" + existing.getName() + "]: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) name = existing.getName();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(name)) break;
            System.out.println("Vehicle name cannot be empty.");
        }

        String type;
        while (true) {
            System.out.println("Select new type [" + existing.getType() + "]:");
            System.out.println("1. Bike");
            System.out.println("2. Car");
            System.out.println("3. Van");
            System.out.println("Press Enter to keep current.");
            System.out.print("Choice: ");
            String choice = scanner.nextLine().trim();
            if (choice.isEmpty()) { type = existing.getType(); break; }
            if ("1".equals(choice)) { type = "Bike"; break; }
            if ("2".equals(choice)) { type = "Car"; break; }
            if ("3".equals(choice)) { type = "Van"; break; }
            System.out.println("Invalid choice.");
        }

        String location;
        while (true) {
            System.out.print("Enter new location [" + existing.getLocation() + "]: ");
            location = scanner.nextLine().trim();
            if (location.isEmpty()) location = existing.getLocation();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(location)) break;
            System.out.println("Location cannot be empty.");
        }

        Double price;
        while (true) {
            System.out.print("Enter new price per day [" + existing.getPricePerDay() + "]: ");
            String priceInput = scanner.nextLine().trim();
            if (priceInput.isEmpty()) {
                price = existing.getPricePerDay();
                break;
            }
            price = ParseHelper.parseDouble(priceInput);
            if (com.tripmate.util.ValidationHelper.isValidPrice(price)) break;
            System.out.println("Invalid price. Please enter a positive number.");
        }

        System.out.println("\n--- Confirm Updated Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name + " | Type: " + type + " | Location: " + location + " | Price/Day: " + price);
        System.out.print("Update this vehicle? (Y/N): ");

        if (ParseHelper.isYes(scanner.nextLine())) {
            Vehicle v = new Vehicle();
            v.setId(id.longValue());
            v.setName(name);
            v.setType(type);
            v.setLocation(location);
            v.setPricePerDay(price);
            v.setAvailable(existing.isAvailable()); // Keep current availability
            vehicleModel.updateVehicle(v);
            System.out.println("Vehicle updated.");
        } else {
            System.out.println("Action cancelled.");
        }
    }

    private void deleteVehicle() {
        System.out.print("Enter vehicle ID to delete: ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id != null) {
            vehicleModel.deleteVehicle(id.longValue());
            System.out.println("Vehicle deleted.");
        }
    }

    public boolean bookVehicle(User user, String selectedLocation) {
        String location = selectedLocation;
        if (location == null) {
            System.out.print("Enter Location to search vehicles: ");
            location = scanner.nextLine().trim();
            if (location.isEmpty()) {
                System.out.println("Location cannot be empty.");
                return false;
            }
        }

        System.out.println("\nAvailable Vehicles in " + location + ":");
        List<Vehicle> allVehicles = vehicleModel.getVehiclesByLocation(location);
        List<Vehicle> availableVehicles = new java.util.ArrayList<>();
        for (Vehicle v : allVehicles) {
            if (v.isAvailable()) {
                availableVehicles.add(v);
            }
        }

        if (availableVehicles.isEmpty()) {
            System.out.println("No vehicles available in this location.");
            return false;
        }

        for (Vehicle v : availableVehicles) {
            System.out.println("ID: " + v.getId() + " | Name: " + v.getName() + " | Type: " + v.getType() + " | Price/Day: " + v.getPricePerDay());
        }

        System.out.print("\nEnter Vehicle ID to book: ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id == null) return false;

        Vehicle vehicle = null;
        for (Vehicle v : availableVehicles) {
            if (v.getId().equals(id.longValue())) {
                vehicle = v;
                break;
            }
        }

        if (vehicle == null) {
            System.out.println("Vehicle not found or already rented.");
            return false;
        }

        Long startDate;
        while (true) {
            System.out.print("Enter Start Date (dd-mm-yyyy): ");
            startDate = ParseHelper.parseDate(scanner.nextLine().trim());
            if (startDate != null && ParseHelper.isTodayOrFuture(startDate)) break;
            System.out.println("Invalid date. Must be today or in the future (dd-mm-yyyy).");
        }

        Long endDate;
        while (true) {
            System.out.print("Enter End Date (dd-mm-yyyy): ");
            endDate = ParseHelper.parseDate(scanner.nextLine().trim());
            if (endDate != null && endDate >= startDate) break;
            System.out.println("Invalid date. End date must be on or after start date.");
        }

        long days = (endDate - startDate) / (1000 * 60 * 60 * 24);
        if (days <= 0) days = 1;

        double total = days * vehicle.getPricePerDay();
        System.out.println("Total Amount: " + total);
        System.out.print("Confirm booking? (Y/N): ");
        if (ParseHelper.isYes(scanner.nextLine().trim())) {
            vehicleModel.bookVehicle(user.getId(), vehicle.getId(), startDate, endDate, total);
            System.out.println("Vehicle booked successfully!");
            return true;
        }
        return false;
    }
}
