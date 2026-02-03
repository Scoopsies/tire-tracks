package io.github.scoopsies;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class CliDisplayTest {

    @Test
    public void rendersCarToConsole() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(out));

        try {
            CliDisplay cliDisplay = new CliDisplay();
            Car car = new Car("Mazda", "Miata", 2003);
            cliDisplay.render(car);
            assertEquals("2003 Mazda Miata\n", out.toString());
        } finally {
            System.setOut(originalOut);
        }

    }
}
