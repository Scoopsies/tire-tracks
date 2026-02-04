package io.github.scoopsies.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.UUID;

public class CarTest {
    String make;
    String model;
    int year;
    Car car;
    Tire tire;

    @BeforeEach
    public void setUp() {
        make = "Mazda";
        model = "Miata";
        year = 2003;
        car = new Car(make, model, year);
        tire = new Tire(UUID.randomUUID(), "Hoosier R7", 0);
    }

    @Test
    public void canCreateCar() {
        assertEquals(make, car.getMake());
        assertEquals(model, car.getModel());
        assertEquals(year, car.getYear());
    }

    @Test
    public void getMountedTireReturnsNullWhenNoTireMounted() {
        assertNull(car.getMountedTire(TirePosition.DRIVER_FRONT));
    }

    @Test
    public void canMountTire() {
        car.mountTire(TirePosition.DRIVER_FRONT, tire, 28);

        MountedTire mounted = car.getMountedTire(TirePosition.DRIVER_FRONT);
        assertNotNull(mounted);
        assertEquals(tire, mounted.getTire());
        assertEquals(28, mounted.getColdPressure());
    }

    @Test
    public void canMountAxle() {
        Tire driverTire = new Tire(UUID.randomUUID(), "Hoosier R7", 0);
        Tire passengerTire = new Tire(UUID.randomUUID(), "Hoosier R7", 0);

        car.mountAxle(Axle.FRONT, driverTire, passengerTire, 28);

        MountedTire driverMounted = car.getMountedTire(TirePosition.DRIVER_FRONT);
        MountedTire passengerMounted = car.getMountedTire(TirePosition.PASSENGER_FRONT);

        assertEquals(driverTire, driverMounted.getTire());
        assertEquals(passengerTire, passengerMounted.getTire());
        assertEquals(28, driverMounted.getColdPressure());
        assertEquals(28, passengerMounted.getColdPressure());
    }

    @Test
    public void canUnmountTire() {
        car.mountTire(TirePosition.DRIVER_FRONT, tire, 28);
        car.unmountTire(TirePosition.DRIVER_FRONT);

        assertNull(car.getMountedTire(TirePosition.DRIVER_FRONT));
    }

    @Test
    public void canSetAxlePressure() {
        Tire driverTire = new Tire(UUID.randomUUID(), "Hoosier R7", 0);
        Tire passengerTire = new Tire(UUID.randomUUID(), "Hoosier R7", 0);
        car.mountAxle(Axle.FRONT, driverTire, passengerTire, 28);

        car.setAxlePressure(Axle.FRONT, 30);

        assertEquals(30, car.getMountedTire(TirePosition.DRIVER_FRONT).getColdPressure());
        assertEquals(30, car.getMountedTire(TirePosition.PASSENGER_FRONT).getColdPressure());
    }
}
