package com.tripmate.features.trippackage;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.TripPackage;
import com.tripmate.data.repository.TripMateDB;

import java.util.List;

public class TripPackageModel {

    public List<TripPackage> getAllPackages() {
        return TripMateDB.getInstance().getPackages();
    }

    public TripPackage getPackageById(Long id) {
        return TripMateDB.getInstance().getPackageById(id);
    }

    public void bookPackage(Long userId, Long packageId, Double amount) {
        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setType(Booking.BookingType.PACKAGE);
        booking.setItemId(packageId);
        booking.setTotalAmount(amount);
        TripMateDB.getInstance().addBooking(booking);
    }
}
