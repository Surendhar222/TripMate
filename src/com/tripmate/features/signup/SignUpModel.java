package com.tripmate.features.signup;

import com.tripmate.data.dto.User;
import com.tripmate.data.repository.TripMateDB;
import com.tripmate.features.signin.SignInView;
import com.tripmate.util.ValidationHelper;

class SignUpModel {

    private SignUpView signUpView = new SignUpView();

    SignUpModel(SignUpView signUpView) {
        this.signUpView = signUpView;
    }

    boolean isValidName(String name) {
        return ValidationHelper.isValidName(name);
    }

    String getEmailValidationError(String email) {
        if (!ValidationHelper.isValidEmail(email)) {
            return "Invalid email format";
        }
        if (TripMateDB.getInstance().getUserByEmail(email) != null) {
            return "Email already exists";
        }
        return null;
    }

    boolean isValidPassword(String password) {
        return ValidationHelper.isValidPassword(password);
    }

    boolean isValidPhoneNumber(String phone) {
        return ValidationHelper.isValidPhoneNumber(phone);
    }

    boolean isValidDateOfBirth(Long dob) {
        return ValidationHelper.isValidDateOfBirth(dob);
    }

    void signUp(User user) {
        if (user == null || !isValidName(user.getName()) || 
            getEmailValidationError(user.getEmail()) != null || 
            !isValidPassword(user.getPassword()) ||
            !isValidPhoneNumber(user.getPhoneNumber()) ||
            !isValidDateOfBirth(user.getDateOfBirth())) {
            signUpView.onSignUpFailed("Invalid user data");
            return;
        }

        User addedUser = TripMateDB.getInstance().addUser(user);
        if (addedUser != null) {
            signUpView.onSignUpSuccessful(addedUser);
        } else {
            signUpView.onSignUpFailed("Internal error occurred");
        }
    }
}
