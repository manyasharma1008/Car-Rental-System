package com.carrental.services;

import com.carrental.models.Booking;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;

public class BookingService {
    private static final Path BOOKINGS_FILE = Paths.get("data/bookings.csv");

    public static synchronized void save(Booking b) {
        try {
            Path parent = BOOKINGS_FILE.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            String line = String.format("%d,%d,%s,%s,%s,%d%n",
                b.getId(), b.getCarId(), escape(b.getCustomerName()),
                b.getFromDate().toString(), b.getToDate().toString(), b.getCreatedAt());
            Files.write(BOOKINGS_FILE, line.getBytes(StandardCharsets.UTF_8),
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String escape(String s) {
        return s.replace(",", " "); // simple escape: remove commas to keep CSV simple
    }
}
