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
    void canCopy() {
        int pressure = 100;
        tire.setPressure(pressure);
        Tire tireCopy = tire.copy();
        assertEquals(tire.getName(), tireCopy.getName());
        assertEquals(tire.getPressure(), tireCopy.getPressure());
    }
}
