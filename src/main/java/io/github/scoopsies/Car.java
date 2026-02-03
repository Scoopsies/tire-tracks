package io.github.scoopsies;

import java.util.EnumMap;
import java.util.Map;

public class Car {
    private final int year;
    private final String make;
    private final String model;
    private final Map<TirePosition, Tire> tires = new EnumMap<>(TirePosition.class);

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake() {
        return make;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public void setTire(TirePosition position, Tire tire) {
        tires.put(position, tire);
    }

    public Tire getTire(TirePosition position) {
        return tires.get(position);
    }

    public void setAxle(Axle axle, Tire tire) {
        if (axle == Axle.FRONT) {
            setTire(TirePosition.DRIVER_FRONT, tire);
            setTire(TirePosition.PASSENGER_FRONT, tire.copy());
        } else {
            setTire(TirePosition.DRIVER_REAR, tire);
            setTire(TirePosition.PASSENGER_REAR, tire.copy());
        }
    }
}
