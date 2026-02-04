package io.github.scoopsies.adapter.presenter;

import io.github.scoopsies.entity.Car;
import io.github.scoopsies.entity.Tire;

public class CliDisplay {

    public CliDisplay() {
    }

    public void render(Car car) {
        String make = car.getMake();
        String model = car.getModel();
        int year = car.getYear();
        String displayString = year + " " + make + " " + model;
        System.out.println(displayString);
    }

    public void render(Tire tire) {
        String name = tire.getName();
        int pressure = tire.getPressure();

        System.out.println("Name: " + name);
        System.out.println("PSI: " + pressure);
    }

    public void render(String message) {
        System.out.println(message);
    }
}
