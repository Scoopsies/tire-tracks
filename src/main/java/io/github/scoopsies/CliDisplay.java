package io.github.scoopsies;

import java.io.PrintStream;

public class CliDisplay {
    private final PrintStream out = System.out;

    CliDisplay() {

    }

    public void render(Car car) {
        String make = car.getMake();
        String model = car.getModel();
        int year = car.getYear();
        String displayString = year + " " + make + " " + model;
        out.println(displayString);
    }




}
