package com.tripmate.features.signup;

import com.tripmate.data.dto.User;
import com.tripmate.util.ConsoleInput;
import com.tripmate.util.ParseHelper;

import java.util.Scanner;

public class SignUpView {

    private final SignUpModel signUpModel;
    private final Scanner scanner;

    public SignUpView() {
        this.signUpModel = new SignUpModel(this);
        this.scanner = ConsoleInput.getScanner();
    }

    public void init() {
        System.out.println();
        System.out.println("Sign Up to TripMate");

        String name;
        while (true) {
            System.out.print("Enter your name: ");
            name = scanner.nextLine().trim();
            if (signUpModel.isValidName(name)) break;
            System.out.println("Invalid name. Name cannot be empty.");
        }

        String email;
        while (true) {
            System.out.print("Enter your email: ");
            email = scanner.nextLine().trim();
            String error = signUpModel.getEmailValidationError(email);
            if (error == null) break;
            System.out.println("Invalid email: " + error);
        }

        String password;
        while (true) {
            System.out.print("Enter your password: ");
            password = scanner.nextLine().trim();
            if (signUpModel.isValidPassword(password)) break;
            System.out.println("Invalid password. Password must be at least 6 characters.");
        }

        String phone;
        while (true) {
            System.out.print("Enter your phone number (10 digits): ");
            phone = scanner.nextLine().trim();
            if (signUpModel.isValidPhoneNumber(phone)) break;
            System.out.println("Invalid phone number. Must be 10 digits.");
        }

        Long dob;
        while (true) {
            System.out.print("Enter your date of birth (dd-mm-yyyy): ");
            dob = ParseHelper.parseDate(scanner.nextLine().trim());
            if (signUpModel.isValidDateOfBirth(dob)) break;
            System.out.println("Invalid date. Must be in dd-mm-yyyy format and in the past.");
        }

        System.out.println("\n--- Please confirm your details ---");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("DOB: " + ParseHelper.formatDate(dob));
        StringBuilder maskedPassword = new StringBuilder();
        for (int i = 0; i < password.length(); i++) maskedPassword.append("*");
        System.out.println("Password: " + maskedPassword.toString());
        System.out.print("Confirm Sign Up? (Y/N): ");

        if (ParseHelper.isYes(scanner.nextLine())) {
            User user = new User();
            user.setName(name);
            user.setEmail(email);
            user.setPassword(password);
            user.setPhoneNumber(phone);
            user.setDateOfBirth(dob);
            user.setRole(User.Role.TRAVELER);
            signUpModel.signUp(user);
        } else {
            System.out.println("Sign up cancelled.");
        }
    }

    void onSignUpSuccessful(User user) {
        System.out.println("Registration successful! Welcome, " + user.getName());
    }

    void onSignUpFailed(String message) {
        System.out.println("Registration failed: " + message);
    }
}
