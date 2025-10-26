package com.carrental.data;

import com.carrental.models.Car;
import java.util.*;

public class CarRepository {
    private static final List<Car> cars = new ArrayList<>();

    static {
        cars.add(new Car(1, "Toyota", "Innova", "MPV", 7, 3500, "https://via.placeholder.com/300x180?text=Innova"));
        cars.add(new Car(2, "Maruti", "Dzire", "Sedan", 5, 2200, "https://via.placeholder.com/300x180?text=Dzire"));
        cars.add(new Car(3, "Hyundai", "i20", "Hatchback", 5, 1800, "https://via.placeholder.com/300x180?text=i20"));
        cars.add(new Car(4, "Mahindra", "Thar", "SUV", 5, 4000, "https://via.placeholder.com/300x180?text=Thar"));
        cars.add(new Car(5, "Honda", "City", "Sedan", 5, 2600, "https://via.placeholder.com/300x180?text=City"));
    }

    public static List<Car> getAll() {
        return Collections.unmodifiableList(cars);
    }

    public static Car findById(int id) {
        for (Car c : cars) if (c.getId() == id) return c;
        return null;
    }
}