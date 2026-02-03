package io.github.scoopsies;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarTest {
    String make = "Mazda";
    String model = "Miata";
    int year = 2003;
    Car car = new Car(make, model, year);

    @BeforeEach
    public void setUp() {
        make = "Mazda";
        model = "Miata";
        year = 2003;
        car = new Car(make, model, year);
    }

    @Test
    public void canCreateCar() {
        assertEquals(make, car.getMake());
        assertEquals(model, car.getModel());
        assertEquals(year, car.getYear());
    }

    @Test
    public void canAddTire(){
        Tire tire = new Tire("Hoosier");
        TirePosition position = TirePosition.DRIVER_FRONT;
        car.setTire(position, tire);
        assertEquals(tire, car.getTire(position));
    }
}
