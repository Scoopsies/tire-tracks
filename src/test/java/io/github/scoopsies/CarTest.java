package io.github.scoopsies;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CarTest {
    @Test
    public void canCreateCar() {
        String make = "Mazda";
        String model = "Miata";
        int year = 2003;
        Car car = new Car(make, model, 2003);
        assertEquals(make, car.getMake());
        assertEquals(model, car.getModel());
        assertEquals(year, car.getYear());
    }


}
