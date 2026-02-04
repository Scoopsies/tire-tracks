package io.github.scoopsies;

import io.github.scoopsies.entity.Tire;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

public class TireAssertions {
    public static void isCopyOf(Tire original, Tire copy) {
        assertNotSame(original, copy);
        assertEquals(original.getName(), copy.getName());
        assertEquals(original.getPressure(), copy.getPressure());
    }
}
