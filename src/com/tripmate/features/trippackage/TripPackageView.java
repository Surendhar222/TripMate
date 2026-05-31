package com.tripmate.features.trippackage;

import com.tripmate.data.dto.TripPackage;
import com.tripmate.data.dto.User;
import com.tripmate.util.ConsoleInput;
import com.tripmate.util.ParseHelper;

import java.util.List;
import java.util.Scanner;

public class TripPackageView {

    private final TripPackageModel packageModel;
    private final Scanner scanner;

    public TripPackageView() {
        this.packageModel = new TripPackageModel();
        this.scanner = ConsoleInput.getScanner();
    }

    public String searchAndSelectPackage(User user) {
        System.out.println("\n--- Available Trip Packages ---");
        List<TripPackage> packages = packageModel.getAllPackages();
        if (packages.isEmpty()) {
            System.out.println("No packages available.");
            return null;
        }

        for (TripPackage p : packages) {
            System.out.println("ID: " + p.getId() + " | " + p.getName() + " | Destination: " + p.getDestination() + " | " + p.getDurationDays() + " Days | Price: " + p.getPrice());
        }

        System.out.print("\nEnter Package ID to select/book trip (or 0 to skip): ");
        Integer id = ParseHelper.parseNonNegativeInt(scanner.nextLine().trim());
        if (id != null && id > 0) {
            TripPackage selected = packageModel.getPackageById(id.longValue());

            if (selected != null) {
                System.out.println("Trip selected: " + selected.getName() + " (" + selected.getDestination() + ")");

                System.out.print("Do you want to book this package now? (Y/N): ");
                if (ParseHelper.isYes(scanner.nextLine().trim())) {
                    packageModel.bookPackage(user.getId(), selected.getId(), selected.getPrice());
                    System.out.println("Package booked successfully!");
                }
                return selected.getDestination();
            } else {
                System.out.println("Package not found.");
            }
        }
        return null;
    }
}
