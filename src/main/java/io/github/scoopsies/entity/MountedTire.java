package io.github.scoopsies.entity;

public class MountedTire {
    private final Tire tire;
    private int coldPressure;

    public MountedTire(Tire tire, int coldPressure) {
        this.tire = tire;
        this.coldPressure = coldPressure;
    }

    public Tire getTire() {
        return tire;
    }

    public int getColdPressure() {
        return coldPressure;
    }

    public void setColdPressure(int coldPressure) {
        this.coldPressure = coldPressure;
    }
}
