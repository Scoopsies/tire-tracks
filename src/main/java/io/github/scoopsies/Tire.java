package io.github.scoopsies;

public class Tire {
    private final String name;
    private TirePosition position;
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

    public void setPosition(TirePosition position) {
        this.position = position;
    }

    public TirePosition getPosition() {
        return position;
    }

    public Tire copy() {
        Tire copy = new Tire(this.name);
        copy.setPressure(this.pressure);
        copy.setPosition(this.position);
        return copy;
    }
}
