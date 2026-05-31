package com.tripmate.features.admin;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.User;
import com.tripmate.data.repository.TripMateDB;

import java.util.List;

class AdminHomeModel {

    private final AdminHomeView adminView;

    AdminHomeModel(AdminHomeView adminView) {
        this.adminView = adminView;
    }

    List<User> getAllUsers() {
        return TripMateDB.getInstance().getUsers();
    }

    void deleteUser(Long userId) {
        TripMateDB.getInstance().deleteUser(userId);
    }

    List<Booking> getAllBookings() {
        return TripMateDB.getInstance().getBookings();
    }
}
