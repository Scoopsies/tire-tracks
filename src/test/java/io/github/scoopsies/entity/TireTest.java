package io.github.scoopsies.entity;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TireTest {
    Tire tire;

    @BeforeEach
    void setUp() {
        tire = new Tire("Hoosier R7");
    }

    @Test
    void canCreateTire() {
        assertEquals("Hoosier R7", tire.getCompound());
        assertEquals(0, tire.getSessionsUsed());
    }

    @Test
    void canTrackSessions() {
        tire.addSession();
        assertEquals(1, tire.getSessionsUsed());

        tire.addSession();
        assertEquals(2, tire.getSessionsUsed());
    }
}
