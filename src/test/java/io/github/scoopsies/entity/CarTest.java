package io.github.scoopsies.entity;

import io.github.scoopsies.TireAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
        tire = new Tire("Hoosier");
    }

    @Test
    public void canCreateCar() {
        assertEquals(make, car.getMake());
        assertEquals(model, car.getModel());
        assertEquals(year, car.getYear());
    }

    @Test
    public void getTireReturnsNullOnUnsetTire() {
        assertNull(car.getTire(TirePosition.DRIVER_FRONT));
    }

    @Test
    public void canSetTire() {
        car.setTire(TirePosition.DRIVER_FRONT, tire);
        assertEquals(tire, car.getTire(TirePosition.DRIVER_FRONT));
    }

    @Test
    public void canSetFrontAxle() {
        tire.setPressure(25);
        car.setAxle(Axle.FRONT, tire);
        assertSame(tire, car.getTire(TirePosition.DRIVER_FRONT));
        Tire passengerTire = car.getTire(TirePosition.PASSENGER_FRONT);
        TireAssertions.isCopyOf(tire, passengerTire);
    }

    @Test
    public void canSetRearAxle() {
        tire.setPressure(25);
        car.setAxle(Axle.REAR, tire);
        assertSame(tire, car.getTire(TirePosition.DRIVER_REAR));
        Tire passengerTire = car.getTire(TirePosition.PASSENGER_REAR);
        TireAssertions.isCopyOf(tire, passengerTire);
    }
}
