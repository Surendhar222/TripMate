package com.tripmate.features.signin;

import com.tripmate.data.dto.User;
import com.tripmate.data.repository.TripMateDB;

class SignInModel {

    private final SignInView signInView;

    SignInModel(SignInView signInView) {
        this.signInView = signInView;
    }

    void signIn(String email, String password) {
        if (email.isEmpty() || password.isEmpty()) {
            signInView.onSignInFailed("Email and password cannot be empty");
            return;
        }

        User user = TripMateDB.getInstance().authenticateUser(email, password);
        if (user != null) {
            signInView.onSignInSuccessful(user);
        } else {
            signInView.onSignInFailed("Invalid email or password");
        }
    }
}
