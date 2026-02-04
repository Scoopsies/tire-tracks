package io.github.scoopsies.adapter.presenter;

import io.github.scoopsies.entity.Car;
import io.github.scoopsies.entity.MountedTire;
import io.github.scoopsies.entity.Tire;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CliDisplayTest {
    private ByteArrayOutputStream out;
    private PrintStream originalOut;
    private CliDisplay cliDisplay;

    @BeforeEach
    void setUp() {
        out = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(out));
        cliDisplay = new CliDisplay();
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    public void rendersCarToConsole() {
        Car car = new Car("Mazda", "Miata", 2003);
        cliDisplay.render(car);
        assertEquals("2003 Mazda Miata\n", out.toString());
    }

    @Test
    public void rendersTireToConsole() {
        Tire tire = new Tire(UUID.randomUUID(), "Hoosier R7", 5);
        cliDisplay.render(tire);
        String[] lines = out.toString().split("\n");
        assertEquals("Compound: Hoosier R7", lines[0]);
        assertEquals("Sessions: 5", lines[1]);
    }

    @Test
    public void rendersMountedTireToConsole() {
        Tire tire = new Tire(UUID.randomUUID(), "Hoosier R7", 0);
        MountedTire mounted = new MountedTire(tire, 28);
        cliDisplay.render(mounted);
        String[] lines = out.toString().split("\n");
        assertEquals("Compound: Hoosier R7", lines[0]);
        assertEquals("Cold PSI: 28", lines[1]);
    }

    @Test
    public void rendersString() {
        cliDisplay.render("Message");
        assertEquals("Message\n", out.toString());
    }
}
