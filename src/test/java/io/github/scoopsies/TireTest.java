package io.github.scoopsies;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TireTest {
    String tireName = "hoosier";
    Tire tire = new Tire("hoosier");

    @Test
    void canCreateTire() {
        assertEquals(tireName, tire.getName());
    }

    @Test
    void canSetPressure() {
        int pressure = 100;
        tire.setPressure(pressure);
        assertEquals(pressure, tire.getPressure());
    }

    @Test
    void canGetPosition() {
        tire.setPosition(TirePosition.DRIVER_FRONT);
        assertEquals(TirePosition.DRIVER_FRONT, tire.getPosition());
    }

    @Test
    void canCopy() {
        int pressure = 100;
        tire.setPressure(pressure);
        tire.setPosition(TirePosition.DRIVER_FRONT);
        Tire tireCopy = tire.copy();
        tireCopy.setPosition(TirePosition.DRIVER_REAR);
        assertEquals(tire.getName(), tireCopy.getName());
        assertEquals(tire.getPressure(), tireCopy.getPressure());
        assertNotEquals(tire.getPosition(), tireCopy.getPosition());
        assertEquals(TirePosition.DRIVER_REAR, tireCopy.getPosition());
    }
}
