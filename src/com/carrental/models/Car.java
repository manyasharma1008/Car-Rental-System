package com.carrental.models;

public class Car {
    private int id;
    private String make;
    private String model;
    private String type;
    private int seats;
    private double pricePerDay;
    private String imageUrl;

    public Car(int id, String make, String model, String type, int seats, double pricePerDay, String imageUrl) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.type = type;
        this.seats = seats;
        this.pricePerDay = pricePerDay;
        this.imageUrl = imageUrl;
    }

    public int getId() { return id; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public String getType() { return type; }
    public int getSeats() { return seats; }
    public double getPricePerDay() { return pricePerDay; }
    public String getImageUrl() { return imageUrl; }

    @Override
    public String toString() {
        return make + " " + model;
    }
}