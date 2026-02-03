package io.github.scoopsies;

import java.util.Objects;

public class Tire {
    private final String name;
    private int pressure;

    public Tire(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPressure(int pressure) {
        this.pressure = pressure;
    }

    public int getPressure() {
        return pressure;
    }


    public Tire copy() {
        Tire copy = new Tire(this.name);
        copy.setPressure(this.pressure);
        return copy;
    }
}
