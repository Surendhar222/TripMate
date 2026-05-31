package com.tripmate.features.traveler;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.Hotel;
import com.tripmate.data.dto.TripPackage;
import com.tripmate.data.dto.User;
import com.tripmate.data.dto.Vehicle;
import com.tripmate.features.hotel.HotelView;
import com.tripmate.features.trippackage.TripPackageView;
import com.tripmate.features.vehicle.VehicleView;
import com.tripmate.util.ConsoleInput;
import com.tripmate.util.ParseHelper;

import java.util.List;
import java.util.Scanner;

public class TravelerHomeView {

    private final User user;
    private final TravelerHomeModel travelerModel;
    private final Scanner scanner;
    private String selectedLocation = null;

    private final VehicleView vehicleView;
    private final HotelView hotelView;
    private final TripPackageView packageView;

    public TravelerHomeView(User user) {
        this.user = user;
        this.travelerModel = new TravelerHomeModel(this);
        this.scanner = ConsoleInput.getScanner();
        this.vehicleView = new VehicleView();
        this.hotelView = new HotelView();
        this.packageView = new TripPackageView();
    }

    public void init() {
        while (true) {
            System.out.println();
            System.out.println("Traveler Menu - Welcome, " + user.getName());
            if (selectedLocation != null) {
                System.out.println("Current Selected Trip Location: " + selectedLocation);
            }
            System.out.println("1. Search Trips (Predefined Packages)");
            System.out.println("2. Book Vehicle");
            System.out.println("3. Book Hotel");
            System.out.println("4. View Itinerary / Booking History");
            System.out.println("5. Make Payment");
            System.out.println("6. Logout");
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    selectedLocation = packageView.searchAndSelectPackage(user);
                    if (selectedLocation != null) {
                        generateReceiptForLastBooking();
                    }
                    break;
                case "2":
                    if (vehicleView.bookVehicle(user, selectedLocation)) {
                        generateReceiptForLastBooking();
                    }
                    break;
                case "3":
                    if (hotelView.bookHotel(user, selectedLocation)) {
                        generateReceiptForLastBooking();
                    }
                    break;
                case "4":
                    viewItinerary();
                    break;
                case "5":
                    makePayment();
                    break;
                case "6":
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void generateReceiptForLastBooking() {
        List<Booking> bookings = travelerModel.getMyBookings(user.getId());
        if (bookings.isEmpty()) return;
        Booking last = bookings.get(bookings.size() - 1);
        printReceipt(last);
    }

    private void printReceipt(Booking booking) {
        System.out.println("\n-------------------------------------------");
        System.out.println("            TRIPMATE BOOKING RECEIPT        ");
        System.out.println("-------------------------------------------");
        System.out.printf(" Booking ID      : %d\n", booking.getId());
        System.out.printf(" Customer Name   : %s\n", user.getName());
        System.out.printf(" Booking Type    : %s\n", booking.getType());

        if (booking.getType() == Booking.BookingType.VEHICLE) {
            Vehicle v = travelerModel.getVehicleById(booking.getItemId());
            if (v != null) {
                System.out.printf(" Item Name       : %s (%s)\n", v.getName(), v.getType());
                System.out.printf(" Location        : %s\n", v.getLocation());
                System.out.printf(" From            : %s\n", ParseHelper.formatDate(booking.getStartDate()));
                System.out.printf(" To              : %s\n", ParseHelper.formatDate(booking.getEndDate()));
            }
        } else if (booking.getType() == Booking.BookingType.HOTEL) {
            Hotel h = travelerModel.getHotelById(booking.getItemId());
            if (h != null) {
                System.out.printf(" Hotel Name      : %s\n", h.getName());
                System.out.printf(" Location        : %s\n", h.getLocation());
                System.out.printf(" Room Type       : %s\n", booking.getRoomType());
                System.out.printf(" Number of Rooms : %d\n", booking.getRoomCount());
                System.out.printf(" From            : %s\n", ParseHelper.formatDate(booking.getStartDate()));
                System.out.printf(" To              : %s\n", ParseHelper.formatDate(booking.getEndDate()));
            }
        } else if (booking.getType() == Booking.BookingType.PACKAGE) {
            TripPackage p = travelerModel.getPackageById(booking.getItemId());
            if (p != null) {
                System.out.printf(" Package Name    : %s\n", p.getName());
                System.out.printf(" Destination     : %s\n", p.getDestination());
                System.out.printf(" Duration        : %d Days\n", p.getDurationDays());
            }
        }

        System.out.println("-------------------------------------------");
        System.out.printf(" TOTAL AMOUNT    : %.2f\n", booking.getTotalAmount());
        System.out.printf(" Payment Status  : %s\n", booking.getPaymentStatus());
        System.out.println("-------------------------------------------");
        System.out.println("       Thank you for choosing TripMate!     ");
        System.out.println("-------------------------------------------\n");
    }

    private void viewItinerary() {
        List<Booking> bookings = travelerModel.getMyBookings(user.getId());
        if (bookings.isEmpty()) {
            System.out.println("You have no bookings.");
            return;
        }
        System.out.println("\nYour Bookings:");
        for (Booking b : bookings) {
            System.out.println("ID: " + b.getId() + " | Type: " + b.getType() + " | Amount: " + b.getTotalAmount() + " | Payment: " + b.getPaymentStatus());
            System.out.print("View full receipt? (Y/N): ");
            if (ParseHelper.isYes(scanner.nextLine().trim())) {
                printReceipt(b);
            }
        }
    }

    private void makePayment() {
        List<Booking> bookings = travelerModel.getMyBookings(user.getId());
        System.out.println("\nPending Payments:");
        boolean found = false;
        for (Booking b : bookings) {
            if (b.getPaymentStatus() == Booking.PaymentStatus.PENDING) {
                System.out.println("Booking ID: " + b.getId() + " | Type: " + b.getType() + " | Amount: " + b.getTotalAmount());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending payments.");
            return;
        }

        System.out.print("\nEnter Booking ID to pay: ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id != null) {
            System.out.print("Confirm payment for Booking ID " + id + "? (Y/N): ");
            if (ParseHelper.isYes(scanner.nextLine())) {
                travelerModel.markAsPaid(id.longValue());
                System.out.println("Payment successful!");
            } else {
                System.out.println("Payment cancelled.");
            }
        }
    }
}
