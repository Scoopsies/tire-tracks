package io.github.scoopsies.entity;

import io.github.scoopsies.TireAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TireTest {
    String tireName;
    Tire tire;

    @BeforeEach
    void setUp() {
        tireName = "hoosier";
        tire = new Tire("hoosier");
    }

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
        tire.setPressure(100);
        Tire copy = tire.copy();
        TireAssertions.isCopyOf(tire, copy);
    }
}
