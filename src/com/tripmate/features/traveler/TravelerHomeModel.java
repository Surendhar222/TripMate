package com.tripmate.features.traveler;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.Hotel;
import com.tripmate.data.dto.TripPackage;
import com.tripmate.data.dto.Vehicle;
import com.tripmate.data.repository.TripMateDB;
import com.tripmate.features.hotel.HotelModel;
import com.tripmate.features.trippackage.TripPackageModel;
import com.tripmate.features.vehicle.VehicleModel;

import java.util.List;

class TravelerHomeModel {

    private final TravelerHomeView travelerView;
    private final VehicleModel vehicleModel;
    private final HotelModel hotelModel;
    private final TripPackageModel packageModel;

    TravelerHomeModel(TravelerHomeView travelerView) {
        this.travelerView = travelerView;
        this.vehicleModel = new VehicleModel();
        this.hotelModel = new HotelModel();
        this.packageModel = new TripPackageModel();
    }

    List<Booking> getMyBookings(Long userId) {
        return TripMateDB.getInstance().getBookingsForUser(userId);
    }

    void markAsPaid(Long bookingId) {
        for (Booking b : TripMateDB.getInstance().getBookings()) {
            if (b.getId().equals(bookingId)) {
                b.setPaymentStatus(Booking.PaymentStatus.PAID);
                return;
            }
        }
    }

    Vehicle getVehicleById(Long id) {
        return vehicleModel.getVehicleById(id);
    }

    Hotel getHotelById(Long id) {
        return hotelModel.getHotelById(id);
    }

    TripPackage getPackageById(Long id) {
        return packageModel.getPackageById(id);
    }
}
