package com.carrental.models;

import java.time.LocalDate;

public class Booking {
    private int id;
    private int carId;
    private String customerName;
    private LocalDate fromDate;
    private LocalDate toDate;
    private long createdAt;

    public Booking(int id, int carId, String customerName, LocalDate fromDate, LocalDate toDate) {
        this.id = id;
        this.carId = carId;
        this.customerName = customerName;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.createdAt = System.currentTimeMillis();
    }

    public int getId() { return id; }
    public int getCarId() { return carId; }
    public String getCustomerName() { return customerName; }
    public LocalDate getFromDate() { return fromDate; }
    public LocalDate getToDate() { return toDate; }
    public long getCreatedAt() { return createdAt; }
}