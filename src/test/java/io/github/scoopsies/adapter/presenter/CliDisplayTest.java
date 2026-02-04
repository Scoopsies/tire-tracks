package io.github.scoopsies.adapter.presenter;

import io.github.scoopsies.entity.Car;
import io.github.scoopsies.entity.Tire;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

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
        Tire tire = new Tire("Hoosier");
        tire.setPressure(30);
        cliDisplay.render(tire);
        String[] lines = out.toString().split("\n");
        assertEquals("Name: Hoosier", lines[0]);
        assertEquals("PSI: 30", lines[1]);
    }

    @Test
    public void rendersString() {
        cliDisplay.render("Message");
        assertEquals("Message\n", out.toString());
    }
}
