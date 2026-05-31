package com.tripmate.data.dto;

public class Hotel {

    private Long id;
    private String name;
    private String location;

    private int totalNormalRooms;
    private int totalDeluxeRooms;
    private int totalSuiteRooms;

    private int availableNormalRooms;
    private int availableDeluxeRooms;
    private int availableSuiteRooms;

    private double priceNormal;
    private double priceDeluxe;
    private double priceSuite;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTotalNormalRooms() {
        return totalNormalRooms;
    }

    public void setTotalNormalRooms(int totalNormalRooms) {
        this.totalNormalRooms = totalNormalRooms;
    }

    public int getTotalDeluxeRooms() {
        return totalDeluxeRooms;
    }

    public void setTotalDeluxeRooms(int totalDeluxeRooms) {
        this.totalDeluxeRooms = totalDeluxeRooms;
    }

    public int getTotalSuiteRooms() {
        return totalSuiteRooms;
    }

    public void setTotalSuiteRooms(int totalSuiteRooms) {
        this.totalSuiteRooms = totalSuiteRooms;
    }

    public int getAvailableNormalRooms() {
        return availableNormalRooms;
    }

    public void setAvailableNormalRooms(int availableNormalRooms) {
        this.availableNormalRooms = availableNormalRooms;
    }

    public int getAvailableDeluxeRooms() {
        return availableDeluxeRooms;
    }

    public void setAvailableDeluxeRooms(int availableDeluxeRooms) {
        this.availableDeluxeRooms = availableDeluxeRooms;
    }

    public int getAvailableSuiteRooms() {
        return availableSuiteRooms;
    }

    public void setAvailableSuiteRooms(int availableSuiteRooms) {
        this.availableSuiteRooms = availableSuiteRooms;
    }

    public double getPriceNormal() {
        return priceNormal;
    }

    public void setPriceNormal(double priceNormal) {
        this.priceNormal = priceNormal;
    }

    public double getPriceDeluxe() {
        return priceDeluxe;
    }

    public void setPriceDeluxe(double priceDeluxe) {
        this.priceDeluxe = priceDeluxe;
    }

    public double getPriceSuite() {
        return priceSuite;
    }

    public void setPriceSuite(double priceSuite) {
        this.priceSuite = priceSuite;
    }
}
