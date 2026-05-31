package com.tripmate.data.repository;

import com.tripmate.data.dto.Booking;
import com.tripmate.data.dto.Hotel;
import com.tripmate.data.dto.TripPackage;
import com.tripmate.data.dto.User;
import com.tripmate.data.dto.Vehicle;
import com.tripmate.util.ConfigManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TripMateDB {

    private TripMateDB() {
        User admin = new User();
        admin.setName("Admin");
        admin.setEmail(ConfigManager.getProperty("admin.email"));
        admin.setPassword(ConfigManager.getProperty("admin.password"));
        admin.setRole(User.Role.ADMIN);
        addUser(admin);

        // Sample Packages
        TripPackage ooty = new TripPackage();
        ooty.setName("Ooty Package");
        ooty.setDestination("Ooty");
        ooty.setDurationDays(5);
        ooty.setPrice(15000);
        addPackage(ooty);

        TripPackage ladakh = new TripPackage();
        ladakh.setName("Ladakh Adventure");
        ladakh.setDestination("Ladakh");
        ladakh.setDurationDays(10);
        ladakh.setPrice(75000);
        addPackage(ladakh);

        TripPackage munnar = new TripPackage();
        munnar.setName("Munnar Hills");
        munnar.setDestination("Munnar");
        munnar.setDurationDays(3);
        munnar.setPrice(8000);
        addPackage(munnar);

        TripPackage manali = new TripPackage();
        manali.setName("Manali Snow");
        manali.setDestination("Manali");
        manali.setDurationDays(7);
        manali.setPrice(25000);
        addPackage(manali);

        TripPackage goa = new TripPackage();
        goa.setName("Goa Beach Party");
        goa.setDestination("Goa");
        goa.setDurationDays(4);
        goa.setPrice(12000);
        addPackage(goa);

        TripPackage rishikesh = new TripPackage();
        rishikesh.setName("Rishikesh Yoga");
        rishikesh.setDestination("Rishikesh");
        rishikesh.setDurationDays(2);
        rishikesh.setPrice(5000);
        addPackage(rishikesh);

        TripPackage jaipur = new TripPackage();
        jaipur.setName("Jaipur Heritage");
        jaipur.setDestination("Jaipur");
        jaipur.setDurationDays(4);
        jaipur.setPrice(10000);
        addPackage(jaipur);

        // Sample Vehicles
        Vehicle v1 = new Vehicle();
        v1.setName("Mountain Bike");
        v1.setType("Bike");
        v1.setPricePerDay(500.0);
        v1.setLocation("Ooty");
        addVehicle(v1);

        Vehicle v2 = new Vehicle();
        v2.setName("Royal Enfield");
        v2.setType("Bike");
        v2.setPricePerDay(1500.0);
        v2.setLocation("Ladakh");
        addVehicle(v2);

        Vehicle v3 = new Vehicle();
        v3.setName("Honda Activa");
        v3.setType("Scooter");
        v3.setPricePerDay(400.0);
        v3.setLocation("Munnar");
        addVehicle(v3);

        Vehicle v4 = new Vehicle();
        v4.setName("Innova Crysta");
        v4.setType("SUV");
        v4.setPricePerDay(3000.0);
        v4.setLocation("Manali");
        addVehicle(v4);

        Vehicle v5 = new Vehicle();
        v5.setName("Mahindra Thar");
        v5.setType("Jeep");
        v5.setPricePerDay(2500.0);
        v5.setLocation("Goa");
        addVehicle(v5);

        Vehicle v6 = new Vehicle();
        v6.setName("RE Himalayan");
        v6.setType("Bike");
        v6.setPricePerDay(1200.0);
        v6.setLocation("Rishikesh");
        addVehicle(v6);

        Vehicle v7 = new Vehicle();
        v7.setName("Honda City");
        v7.setType("Sedan");
        v7.setPricePerDay(1800.0);
        v7.setLocation("Jaipur");
        addVehicle(v7);

        // Sample Hotels
        Hotel h1 = new Hotel();
        h1.setName("Ooty Resort");
        h1.setLocation("Ooty");
        h1.setTotalNormalRooms(10); h1.setAvailableNormalRooms(10); h1.setPriceNormal(2000.0);
        h1.setTotalDeluxeRooms(5); h1.setAvailableDeluxeRooms(5); h1.setPriceDeluxe(3500.0);
        h1.setTotalSuiteRooms(2); h1.setAvailableSuiteRooms(2); h1.setPriceSuite(6000.0);
        addHotel(h1);

        Hotel h2 = new Hotel();
        h2.setName("Ladakh Heights");
        h2.setLocation("Ladakh");
        h2.setTotalNormalRooms(5); h2.setAvailableNormalRooms(5); h2.setPriceNormal(4000.0);
        h2.setTotalDeluxeRooms(3); h2.setAvailableDeluxeRooms(3); h2.setPriceDeluxe(7000.0);
        h2.setTotalSuiteRooms(1); h2.setAvailableSuiteRooms(1); h2.setPriceSuite(12000.0);
        addHotel(h2);

        Hotel h3 = new Hotel();
        h3.setName("Munnar Green");
        h3.setLocation("Munnar");
        h3.setTotalNormalRooms(15); h3.setAvailableNormalRooms(15); h3.setPriceNormal(1500.0);
        h3.setTotalDeluxeRooms(10); h3.setAvailableDeluxeRooms(10); h3.setPriceDeluxe(2500.0);
        h3.setTotalSuiteRooms(5); h3.setAvailableSuiteRooms(5); h3.setPriceSuite(4500.0);
        addHotel(h3);
    }

    private static TripMateDB tripMateDB = null;

    public static final TripMateDB getInstance() {
        if (tripMateDB == null) {
            tripMateDB = new TripMateDB();
        }
        return tripMateDB;
    }

    private final List<User> users = new ArrayList<>();
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Hotel> hotels = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final List<TripPackage> packages = new ArrayList<>();

    private long userPk = 0L;
    private long vehiclePk = 0L;
    private long hotelPk = 0L;
    private long bookingPk = 0L;
    private long packagePk = 0L;

    public User addUser(User user) {
        if (user == null) return null;
        if (user.getEmail() == null || user.getEmail().trim().isEmpty()) return null;

        userPk++;
        user.setId(userPk);
        if (user.getRole() == null) {
            user.setRole(User.Role.TRAVELER);
        }
        users.add(user);
        return user;
    }

    public User getUserByEmail(String email) {
        if (email == null) return null;
        String key = email.trim().toLowerCase(Locale.ROOT);
        if (key.isEmpty()) return null;
        for (User current : users) {
            if (current.getEmail() != null
                    && current.getEmail().trim().toLowerCase(Locale.ROOT).equals(key)) {
                return current;
            }
        }
        return null;
    }

    public User authenticateUser(String email, String password) {
        User user = getUserByEmail(email);
        if (user == null) return null;
        if (password == null || !password.equals(user.getPassword())) return null;
        return user;
    }

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }

    public void deleteUser(Long userId) {
        users.removeIf(u -> u.getId().equals(userId));
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        if (vehicle == null) return null;
        vehiclePk++;
        vehicle.setId(vehiclePk);
        vehicles.add(vehicle);
        return vehicle;
    }

    public void updateVehicle(Vehicle vehicle) {
        if (vehicle == null || vehicle.getId() == null) return;
        for (int i = 0; i < vehicles.size(); i++) {
            if (vehicle.getId().equals(vehicles.get(i).getId())) {
                vehicles.set(i, vehicle);
                return;
            }
        }
    }

    public void deleteVehicle(Long vehicleId) {
        vehicles.removeIf(v -> v.getId().equals(vehicleId));
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public Hotel addHotel(Hotel hotel) {
        if (hotel == null) return null;
        hotelPk++;
        hotel.setId(hotelPk);
        hotels.add(hotel);
        return hotel;
    }

    public void updateHotel(Hotel hotel) {
        if (hotel == null || hotel.getId() == null) return;
        for (int i = 0; i < hotels.size(); i++) {
            if (hotel.getId().equals(hotels.get(i).getId())) {
                hotels.set(i, hotel);
                return;
            }
        }
    }

    public void deleteHotel(Long hotelId) {
        hotels.removeIf(h -> h.getId().equals(hotelId));
    }

    public List<Hotel> getHotels() {
        return new ArrayList<>(hotels);
    }

    public Booking addBooking(Booking booking) {
        if (booking == null) return null;
        bookingPk++;
        booking.setId(bookingPk);
        if (booking.getStatus() == null) {
            booking.setStatus(Booking.BookingStatus.BOOKED);
        }
        if (booking.getPaymentStatus() == null) {
            booking.setPaymentStatus(Booking.PaymentStatus.PENDING);
        }
        bookings.add(booking);
        return booking;
    }

    public List<Booking> getBookings() {
        return new ArrayList<>(bookings);
    }

    public List<Booking> getBookingsForUser(Long userId) {
        List<Booking> result = new ArrayList<>();
        if (userId == null) return result;
        for (Booking current : bookings) {
            if (userId.equals(current.getUserId())) {
                result.add(current);
            }
        }
        return result;
    }

    public TripPackage addPackage(TripPackage tripPackage) {
        if (tripPackage == null) return null;
        packagePk++;
        tripPackage.setId(packagePk);
        packages.add(tripPackage);
        return tripPackage;
    }

    public List<TripPackage> getPackages() {
        return new ArrayList<>(packages);
    }

    public TripPackage getPackageById(Long id) {
        if (id == null) return null;
        for (TripPackage p : packages) {
            if (p.getId().equals(id)) return p;
        }
        return null;
    }
}
