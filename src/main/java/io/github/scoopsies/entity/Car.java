package io.github.scoopsies.entity;

import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;

public class Car {
    private final UUID id;
    private final int year;
    private final String make;
    private final String model;
    private final Map<TirePosition, MountedTire> mountedTires = new EnumMap<>(TirePosition.class);

    public Car(String make, String model, int year) {
        this(null, make, model, year);
    }

    public Car(UUID id, String make, String model, int year) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public UUID getId() {
        return id;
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

    public void mountTire(TirePosition position, Tire tire, int coldPressure) {
        mountedTires.put(position, new MountedTire(tire, coldPressure));
    }

    public void mountAxle(Axle axle, Tire driverSide, Tire passengerSide, int coldPressure) {
        if (axle == Axle.FRONT) {
            mountTire(TirePosition.DRIVER_FRONT, driverSide, coldPressure);
            mountTire(TirePosition.PASSENGER_FRONT, passengerSide, coldPressure);
        } else {
            mountTire(TirePosition.DRIVER_REAR, driverSide, coldPressure);
            mountTire(TirePosition.PASSENGER_REAR, passengerSide, coldPressure);
        }
    }

    public MountedTire getMountedTire(TirePosition position) {
        return mountedTires.get(position);
    }

    public void unmountTire(TirePosition position) {
        mountedTires.remove(position);
    }

    public void setAxlePressure(Axle axle, int coldPressure) {
        if (axle == Axle.FRONT) {
            setPressureIfMounted(TirePosition.DRIVER_FRONT, coldPressure);
            setPressureIfMounted(TirePosition.PASSENGER_FRONT, coldPressure);
        } else {
            setPressureIfMounted(TirePosition.DRIVER_REAR, coldPressure);
            setPressureIfMounted(TirePosition.PASSENGER_REAR, coldPressure);
        }
    }

    private void setPressureIfMounted(TirePosition position, int coldPressure) {
        MountedTire mounted = mountedTires.get(position);
        if (mounted != null) {
            mounted.setColdPressure(coldPressure);
        }
    }
}
