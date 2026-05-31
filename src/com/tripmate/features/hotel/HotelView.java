package com.tripmate.features.hotel;

import com.tripmate.data.dto.Hotel;
import com.tripmate.data.dto.User;
import com.tripmate.util.ConsoleInput;
import com.tripmate.util.ParseHelper;

import java.util.List;
import java.util.Scanner;

public class HotelView {

    private final HotelModel hotelModel;
    private final Scanner scanner;

    public HotelView() {
        this.hotelModel = new HotelModel();
        this.scanner = ConsoleInput.getScanner();
    }

    // --- Admin Actions ---

    public void manageHotels() {
        while (true) {
            System.out.println("\nManage Hotels");
            System.out.println("1. List Hotels");
            System.out.println("2. Add Hotel");
            System.out.println("3. Update Hotel");
            System.out.println("4. Delete Hotel");
            System.out.println("5. Back");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            if ("5".equals(choice)) break;

            switch (choice) {
                case "1":
                    listAllHotels();
                    break;
                case "2":
                    addHotel();
                    break;
                case "3":
                    updateHotel();
                    break;
                case "4":
                    deleteHotel();
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void listAllHotels() {
        List<Hotel> hotels = hotelModel.getAllHotels();
        if (hotels.isEmpty()) {
            System.out.println("No hotels found.");
            return;
        }
        for (Hotel h : hotels) {
            System.out.println("ID: " + h.getId() + " | Name: " + h.getName() + " | Location: " + h.getLocation());
            System.out.println("   Normal: " + h.getAvailableNormalRooms() + "/" + h.getTotalNormalRooms() + " rooms @ " + h.getPriceNormal());
            System.out.println("   Deluxe: " + h.getAvailableDeluxeRooms() + "/" + h.getTotalDeluxeRooms() + " rooms @ " + h.getPriceDeluxe());
            System.out.println("   Suite : " + h.getAvailableSuiteRooms() + "/" + h.getTotalSuiteRooms() + " rooms @ " + h.getPriceSuite());
        }
    }

    private void addHotel() {
        String name;
        while (true) {
            System.out.print("Enter hotel name: ");
            name = scanner.nextLine().trim();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(name)) break;
            System.out.println("Hotel name cannot be empty.");
        }

        String location;
        while (true) {
            System.out.print("Enter location: ");
            location = scanner.nextLine().trim();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(location)) break;
            System.out.println("Location cannot be empty.");
        }

        int normalCount = askInt("Enter number of normal rooms: ", 0);
        double normalPrice = askDouble("Enter price for normal room: ", 0.0);

        int deluxeCount = askInt("Enter number of deluxe rooms: ", 0);
        double deluxePrice = askDouble("Enter price for deluxe room: ", 0.0);

        int suiteCount = askInt("Enter number of suite rooms: ", 0);
        double suitePrice = askDouble("Enter price for suite room: ", 0.0);

        System.out.println("\n--- Confirm Hotel Details ---");
        System.out.println("Name: " + name + " | Location: " + location);
        System.out.println("Normal: " + normalCount + " rooms @ " + normalPrice);
        System.out.println("Deluxe: " + deluxeCount + " rooms @ " + deluxePrice);
        System.out.println("Suite : " + suiteCount + " rooms @ " + suitePrice);
        System.out.print("Add this hotel? (Y/N): ");

        if (ParseHelper.isYes(scanner.nextLine())) {
            Hotel h = new Hotel();
            h.setName(name);
            h.setLocation(location);
            h.setTotalNormalRooms(normalCount); h.setAvailableNormalRooms(normalCount); h.setPriceNormal(normalPrice);
            h.setTotalDeluxeRooms(deluxeCount); h.setAvailableDeluxeRooms(deluxeCount); h.setPriceDeluxe(deluxePrice);
            h.setTotalSuiteRooms(suiteCount); h.setAvailableSuiteRooms(suiteCount); h.setPriceSuite(suitePrice);
            hotelModel.addHotel(h);
            System.out.println("Hotel added.");
        } else {
            System.out.println("Action cancelled.");
        }
    }

    private int askInt(String prompt, int min) {
        while (true) {
            System.out.print(prompt);
            Integer val = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
            if (val != null && val >= min) return val;
            System.out.println("Invalid input. Please enter a number >= " + min);
        }
    }

    private double askDouble(String prompt, double min) {
        while (true) {
            System.out.print(prompt);
            Double val = ParseHelper.parseDouble(scanner.nextLine().trim());
            if (val != null && val >= min) return val;
            System.out.println("Invalid input. Please enter a number >= " + min);
        }
    }

    private void updateHotel() {
        System.out.print("Enter hotel ID to update: ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id == null) {
            System.out.println("Invalid ID.");
            return;
        }

        Hotel existing = hotelModel.getHotelById(id.longValue());
        if (existing == null) {
            System.out.println("Hotel not found.");
            return;
        }

        String name;
        while (true) {
            System.out.print("Enter new name [" + existing.getName() + "]: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) name = existing.getName();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(name)) break;
            System.out.println("Hotel name cannot be empty.");
        }

        String location;
        while (true) {
            System.out.print("Enter new location [" + existing.getLocation() + "]: ");
            location = scanner.nextLine().trim();
            if (location.isEmpty()) location = existing.getLocation();
            if (com.tripmate.util.ValidationHelper.isValidNonEmpty(location)) break;
            System.out.println("Location cannot be empty.");
        }

        int normalCount = askInt("Enter new normal room count [" + existing.getTotalNormalRooms() + "]: ", 0);
        double normalPrice = askDouble("Enter new normal room price [" + existing.getPriceNormal() + "]: ", 0.0);
        int deluxeCount = askInt("Enter new deluxe room count [" + existing.getTotalDeluxeRooms() + "]: ", 0);
        double deluxePrice = askDouble("Enter new deluxe room price [" + existing.getPriceDeluxe() + "]: ", 0.0);
        int suiteCount = askInt("Enter new suite room count [" + existing.getTotalSuiteRooms() + "]: ", 0);
        double suitePrice = askDouble("Enter new suite room price [" + existing.getPriceSuite() + "]: ", 0.0);

        System.out.println("\n--- Confirm Updated Details ---");
        System.out.println("Name: " + name + " | Location: " + location);
        System.out.println("Normal: " + normalCount + " rooms @ " + normalPrice);
        System.out.println("Deluxe: " + deluxeCount + " rooms @ " + deluxePrice);
        System.out.println("Suite : " + suiteCount + " rooms @ " + suitePrice);
        System.out.print("Update this hotel? (Y/N): ");

        if (ParseHelper.isYes(scanner.nextLine())) {
            Hotel h = new Hotel();
            h.setId(id.longValue());
            h.setName(name);
            h.setLocation(location);
            h.setTotalNormalRooms(normalCount); 
            // Reset availability based on new count for simplicity, or we could adjust it
            h.setAvailableNormalRooms(normalCount); h.setPriceNormal(normalPrice);
            h.setTotalDeluxeRooms(deluxeCount); h.setAvailableDeluxeRooms(deluxeCount); h.setPriceDeluxe(deluxePrice);
            h.setTotalSuiteRooms(suiteCount); h.setAvailableSuiteRooms(suiteCount); h.setPriceSuite(suitePrice);
            hotelModel.updateHotel(h);
            System.out.println("Hotel updated.");
        } else {
            System.out.println("Action cancelled.");
        }
    }

    private void deleteHotel() {
        System.out.print("Enter hotel ID to delete: ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id != null) {
            hotelModel.deleteHotel(id.longValue());
            System.out.println("Hotel deleted.");
        }
    }

    // --- Traveler Actions ---

    public boolean bookHotel(User user, String selectedLocation) {
        String location = selectedLocation;
        if (location == null) {
            System.out.print("Enter Location to search hotels: ");
            location = scanner.nextLine().trim();
            if (location.isEmpty()) {
                System.out.println("Location cannot be empty.");
                return false;
            }
        }

        System.out.println("\nAvailable Hotels in " + location + ":");
        List<Hotel> hotels = hotelModel.getHotelsByLocation(location);
        if (hotels.isEmpty()) {
            System.out.println("No hotels available in this location.");
            return false;
        }

        for (Hotel h : hotels) {
            System.out.println("ID: " + h.getId() + " | Name: " + h.getName());
            System.out.println("   Normal: " + h.getAvailableNormalRooms() + " avail @ " + h.getPriceNormal());
            System.out.println("   Deluxe: " + h.getAvailableDeluxeRooms() + " avail @ " + h.getPriceDeluxe());
            System.out.println("   Suite : " + h.getAvailableSuiteRooms() + " avail @ " + h.getPriceSuite());
        }

        System.out.print("\nEnter Hotel ID to book: ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id == null) return false;

        Hotel hotel = null;
        for (Hotel h : hotels) {
            if (h.getId().equals(id.longValue())) {
                hotel = h;
                break;
            }
        }

        if (hotel == null) {
            System.out.println("Hotel not found in this location.");
            return false;
        }

        System.out.println("\nSelect Room Type:");
        System.out.println("1. Normal Room [2 adults] (" + hotel.getAvailableNormalRooms() + " left)");
        System.out.println("2. Deluxe Room [3 adults] (" + hotel.getAvailableDeluxeRooms() + " left)");
        System.out.println("3. Suite Room [4 adults] (" + hotel.getAvailableSuiteRooms() + " left)");
        System.out.print("Choice: ");
        String rtChoice = scanner.nextLine().trim();
        String roomType = "";
        double price = 0;
        int availableRooms = 0;

        switch (rtChoice) {
            case "1":
                roomType = "Normal";
                price = hotel.getPriceNormal();
                availableRooms = hotel.getAvailableNormalRooms();
                break;
            case "2":
                roomType = "Deluxe";
                price = hotel.getPriceDeluxe();
                availableRooms = hotel.getAvailableDeluxeRooms();
                break;
            case "3":
                roomType = "Suite";
                price = hotel.getPriceSuite();
                availableRooms = hotel.getAvailableSuiteRooms();
                break;
            default:
                System.out.println("Invalid choice.");
                return false;
        }

        if (availableRooms <= 0) {
            System.out.println("Sorry, no " + roomType + " rooms available in this hotel.");
            return false;
        }

        int roomCount;
        while (true) {
            System.out.print("How many rooms do you want to book? (Available: " + availableRooms + "): ");
            roomCount = askInt("", 1);
            if (roomCount <= availableRooms) break;
            System.out.println("Not enough rooms available.");
        }

        Long startDate;
        while (true) {
            System.out.print("Enter Check-in Date (dd-mm-yyyy): ");
            startDate = ParseHelper.parseDate(scanner.nextLine().trim());
            if (startDate != null && ParseHelper.isTodayOrFuture(startDate)) break;
            System.out.println("Invalid date. Must be today or in the future (dd-mm-yyyy).");
        }

        Long endDate;
        while (true) {
            System.out.print("Enter Check-out Date (dd-mm-yyyy): ");
            endDate = ParseHelper.parseDate(scanner.nextLine().trim());
            if (endDate != null && endDate > startDate) break;
            System.out.println("Invalid date. Check-out must be after check-in.");
        }

        long nights = (endDate - startDate) / (1000 * 60 * 60 * 24);
        if (nights <= 0) nights = 1;

        double total = nights * price * roomCount;
        System.out.println("Selected Room Type: " + roomType);
        System.out.println("Number of Rooms: " + roomCount);
        System.out.println("Total Amount: " + total);
        System.out.print("Confirm booking? (Y/N): ");
        if (ParseHelper.isYes(scanner.nextLine().trim())) {
            hotelModel.bookHotel(user.getId(), hotel.getId(), startDate, endDate, total, roomType, roomCount);
            System.out.println("Hotel booked successfully!");
            return true;
        }
        return false;
    }
}
