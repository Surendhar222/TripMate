package com.tripmate.features.hotel;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.Hotel;
import com.tripmate.data.repository.TripMateDB;

import java.util.ArrayList;
import java.util.List;

public class HotelModel {

    public List<Hotel> getAllHotels() {
        return TripMateDB.getInstance().getHotels();
    }

    public List<Hotel> getHotelsByLocation(String location) {
        List<Hotel> all = getAllHotels();
        if (location == null || location.isEmpty()) return all;
        List<Hotel> filtered = new ArrayList<>();
        for (Hotel h : all) {
            if (h.getLocation() != null && h.getLocation().equalsIgnoreCase(location)) {
                filtered.add(h);
            }
        }
        return filtered;
    }

    public void addHotel(Hotel hotel) {
        TripMateDB.getInstance().addHotel(hotel);
    }

    public void updateHotel(Hotel hotel) {
        TripMateDB.getInstance().updateHotel(hotel);
    }

    public void deleteHotel(Long hotelId) {
        TripMateDB.getInstance().deleteHotel(hotelId);
    }

    public void bookHotel(Long userId, Long hotelId, Long startDate, Long endDate, Double amount, String roomType, int roomCount) {
        Hotel hotel = getHotelById(hotelId);
        if (hotel != null) {
            if ("Normal".equalsIgnoreCase(roomType)) {
                hotel.setAvailableNormalRooms(hotel.getAvailableNormalRooms() - roomCount);
            } else if ("Deluxe".equalsIgnoreCase(roomType)) {
                hotel.setAvailableDeluxeRooms(hotel.getAvailableDeluxeRooms() - roomCount);
            } else if ("Suite".equalsIgnoreCase(roomType)) {
                hotel.setAvailableSuiteRooms(hotel.getAvailableSuiteRooms() - roomCount);
            }
            TripMateDB.getInstance().updateHotel(hotel);
        }

        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setType(Booking.BookingType.HOTEL);
        booking.setItemId(hotelId);
        booking.setStartDate(startDate);
        booking.setEndDate(endDate);
        booking.setTotalAmount(amount);
        booking.setRoomType(roomType);
        booking.setRoomCount(roomCount);
        TripMateDB.getInstance().addBooking(booking);
    }

    public Hotel getHotelById(Long id) {
        for (Hotel h : getAllHotels()) {
            if (h.getId().equals(id)) return h;
        }
        return null;
    }
}
