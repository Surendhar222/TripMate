package com.tripmate.util;

import java.util.regex.Pattern;

public class ValidationHelper {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6;
    }

    public static boolean isValidPhoneNumber(String phone) {
        if (phone == null) return false;
        String trimmed = phone.trim();
        if (trimmed.length() != 10) return false;
        for (int i = 0; i < trimmed.length(); i++) {
            char c = trimmed.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }

    public static boolean isValidDateOfBirth(Long dob) {
        if (dob == null) return false;
        // Should be in the past
        return dob < System.currentTimeMillis();
    }
    
    public static boolean isValidPrice(Double price) {
        return price != null && price > 0;
    }
    
    public static boolean isValidNonEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
