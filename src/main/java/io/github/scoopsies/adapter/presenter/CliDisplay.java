package io.github.scoopsies.adapter.presenter;

import io.github.scoopsies.entity.Car;
import io.github.scoopsies.entity.MountedTire;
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
        System.out.println("Compound: " + tire.getCompound());
        System.out.println("Sessions: " + tire.getSessionsUsed());
    }

    public void render(MountedTire mountedTire) {
        System.out.println("Compound: " + mountedTire.getTire().getCompound());
        System.out.println("Cold PSI: " + mountedTire.getColdPressure());
    }

    public void render(String message) {
        System.out.println(message);
    }
}
