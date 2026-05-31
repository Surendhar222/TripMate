package com.tripmate.features.vehicle;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.Vehicle;
import com.tripmate.data.repository.TripMateDB;

import java.util.ArrayList;
import java.util.List;

public class VehicleModel {

    public List<Vehicle> getAllVehicles() {
        return TripMateDB.getInstance().getVehicles();
    }

    public List<Vehicle> getVehiclesByLocation(String location) {
        List<Vehicle> all = getAllVehicles();
        if (location == null || location.isEmpty()) return all;
        List<Vehicle> filtered = new ArrayList<>();
        for (Vehicle v : all) {
            if (v.getLocation() != null && v.getLocation().equalsIgnoreCase(location)) {
                filtered.add(v);
            }
        }
        return filtered;
    }

    public void addVehicle(Vehicle vehicle) {
        TripMateDB.getInstance().addVehicle(vehicle);
    }

    public void updateVehicle(Vehicle vehicle) {
        TripMateDB.getInstance().updateVehicle(vehicle);
    }

    public void deleteVehicle(Long vehicleId) {
        TripMateDB.getInstance().deleteVehicle(vehicleId);
    }

    public void bookVehicle(Long userId, Long vehicleId, Long startDate, Long endDate, Double amount) {
        Vehicle vehicle = getVehicleById(vehicleId);
        if (vehicle != null) {
            vehicle.setAvailable(false);
            TripMateDB.getInstance().updateVehicle(vehicle);
        }

        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setType(Booking.BookingType.VEHICLE);
        booking.setItemId(vehicleId);
        booking.setStartDate(startDate);
        booking.setEndDate(endDate);
        booking.setTotalAmount(amount);
        TripMateDB.getInstance().addBooking(booking);
    }

    public Vehicle getVehicleById(Long id) {
        for (Vehicle v : getAllVehicles()) {
            if (v.getId().equals(id)) return v;
        }
        return null;
    }
}
