package com.tripmate.features.signin;

import com.tripmate.data.dto.User;
import com.tripmate.features.admin.AdminHomeView;
import com.tripmate.features.traveler.TravelerHomeView;
import com.tripmate.util.ConsoleInput;

import java.util.Scanner;

public class SignInView {

    private final SignInModel signInModel;
    private final Scanner scanner;

    public SignInView() {
        this.signInModel = new SignInModel(this);
        this.scanner = ConsoleInput.getScanner();
    }

    public void init() {
        System.out.println();
        System.out.println("Sign In to TripMate");

        String email;
        while (true) {
            System.out.print("Enter your email: ");
            email = scanner.nextLine().trim();
            if (com.tripmate.util.ValidationHelper.isValidEmail(email)) break;
            System.out.println("Invalid email format.");
        }

        System.out.print("Enter your password: ");
        String password = scanner.nextLine().trim();

        System.out.println("\n--- Confirm Sign In ---");
        System.out.println("Email: " + email);
        System.out.print("Continue to Sign In? (Y/N): ");
        if (com.tripmate.util.ParseHelper.isYes(scanner.nextLine())) {
            signInModel.signIn(email, password);
        } else {
            System.out.println("Sign in cancelled.");
        }
    }

    void onSignInSuccessful(User user) {
        System.out.println("Login successful! Welcome, " + user.getName());
        if (user.getRole() == User.Role.ADMIN) {
            new AdminHomeView().init();
        } else {
            new TravelerHomeView(user).init();
        }
    }

    void onSignInFailed(String message) {
        System.out.println("Login failed: " + message);
    }
}
